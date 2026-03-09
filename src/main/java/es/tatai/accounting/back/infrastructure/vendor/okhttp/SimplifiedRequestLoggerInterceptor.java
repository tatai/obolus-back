package es.tatai.accounting.back.infrastructure.vendor.okhttp;

import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import okio.Buffer;
import okio.BufferedSource;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class SimplifiedRequestLoggerInterceptor implements Interceptor {

	private static final String EMPTY_BODY_WARNING = "(body empty)";
	private static final String BINARY_MESSAGE_BODY_WARNING = "(binary body omitted)";
	private static final String MULTIPART_MESSAGE_BODY_WARNING = "(binary body omitted)";
	private static final String UNKNOWN_MESSAGE_ENCODING_BODY_WARNING = "(encoded body omitted)";
	private static final String DUPLEX_MESSAGE_BODY_WARNING = "(duplex request body omitted)";
	private static final String NULL_RESPONSE_MESSAGE = "(response null)";
	private static final String NULL_BODY_MESSAGE = "(body null)";
	private static final long NULL_RESPONSE_CODE = 0;

	private final HttpLoggingInterceptor.Logger logger;
	private final CorrelationTokenGenerator tokenGenerator;

	public SimplifiedRequestLoggerInterceptor(CorrelationTokenGenerator tokenGenerator) {
		this(HttpLoggingInterceptor.Logger.DEFAULT, tokenGenerator);
	}

	public SimplifiedRequestLoggerInterceptor(
		HttpLoggingInterceptor.Logger logger,
		CorrelationTokenGenerator tokenGenerator
	) {
		this.logger = logger;
		this.tokenGenerator = tokenGenerator;
	}

	@Override
	public Response intercept(Chain chain) throws IOException {
		Request request = chain.request();

		String correlation = this.tokenGenerator.generate();

		this.logRequest(this.logger, request, correlation);

		Response response;
		long startTime = System.nanoTime();
		try {
			response = this.sendRequest(chain, request);
		} catch(Exception e) {
			this.logger.log("Request failed: " + e);
			throw e;
		}
		long requestTime = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startTime);

		this.logResponse(this.logger, response, correlation, requestTime);

		return response;
	}

	private void logRequest(
		HttpLoggingInterceptor.Logger logger,
		Request request,
		String correlation
	) throws IOException {
		RequestBody requestBody = request.body();
		boolean hasRequestBody = requestBody != null;

		long requestContentLength = (hasRequestBody && requestBody.contentLength() != -1L) ?
			requestBody.contentLength() : 0;

		String body = this.getRequestBody(request);

		String requestLogLine = String.format(
			"%s %s %s %s %d",
			correlation,
			request.method(),
			request.url(),
			body,
			requestContentLength
		);
		logger.log(requestLogLine);
	}

	private void logResponse(
		HttpLoggingInterceptor.Logger logger,
		Response response,
		String correlation,
		long requestTime
	) throws IOException {
		long contentLength = (response != null && response.body() != null) ? response.body().contentLength() : 0;

		logger.log(String.format(
			"%s HTTP %d %s %d %d",
			correlation,
			nonNull(response) ? response.code() : NULL_RESPONSE_CODE,
			this.getResponseBody(response),
			contentLength,
			requestTime
		));
	}

	private Response sendRequest(Chain chain, Request request) throws IOException {
		return chain.proceed(request);
	}

	private String getRequestBody(Request request) throws IOException {
		RequestBody body = request.body();

		if(isNull(body)) {
			return EMPTY_BODY_WARNING;
		}

		if(this.bodyIsMultipart(body.contentType())) {
			return MULTIPART_MESSAGE_BODY_WARNING;
		}

		if(this.bodyHasUnknownEncoding(request.headers())) {
			return UNKNOWN_MESSAGE_ENCODING_BODY_WARNING;
		}
		else if(body.isDuplex()) {
			return DUPLEX_MESSAGE_BODY_WARNING;
		}
		else {
			Buffer buffer = new Buffer();
			body.writeTo(buffer);
			Charset charset = this.extractCharset(body.contentType());

			if(this.isPlaintext(buffer)) {
				return buffer.readString(charset);
			}
			else {
				return BINARY_MESSAGE_BODY_WARNING;
			}
		}
	}

	private String getResponseBody(Response response) throws IOException {
		if(isNull(response)) {
			return NULL_RESPONSE_MESSAGE;
		}
		else if(isNull(response.body())) {
			return NULL_BODY_MESSAGE;
		}

		Headers headers = response.headers();
		ResponseBody body = response.body();

		if(this.bodyHasUnknownEncoding(headers)) {
			return UNKNOWN_MESSAGE_ENCODING_BODY_WARNING;
		}

		BufferedSource source = body.source();
		source.request(9223372036854775807L);

		Buffer buffer = source.getBuffer();
		Charset charset = this.extractCharset(body.contentType());

		if(!this.isPlaintext(buffer)) {
			return BINARY_MESSAGE_BODY_WARNING;
		}

		return buffer.clone().readString(charset).replace("\n", "");
	}

	private Charset extractCharset(MediaType contentType) {
		if(contentType != null) {
			return contentType.charset(StandardCharsets.UTF_8);
		}

		return StandardCharsets.UTF_8;
	}

	private boolean bodyHasUnknownEncoding(Headers headers) {
		String contentEncoding = headers.get("Content-Encoding");
		return nonNull(contentEncoding)
			&& !contentEncoding.equalsIgnoreCase("identity")
			&& !contentEncoding.equalsIgnoreCase(
			"gzip");
	}

	private boolean bodyIsMultipart(MediaType mediaType) {
		if(isNull(mediaType)) {
			return false;
		}
		return mediaType.type().equalsIgnoreCase("multipart");
	}

	private boolean isPlaintext(Buffer buffer) {
		try {
			Buffer prefix = new Buffer();
			long byteCount = Math.min(64, buffer.size());
			buffer.copyTo(prefix, 0L, byteCount);

			for(int i = 0; i < 16 && !prefix.exhausted(); ++i) {
				int codePoint = prefix.readUtf8CodePoint();
				if(Character.isISOControl(codePoint) && !Character.isWhitespace(codePoint)) {
					return false;
				}
			}

			return true;
		} catch(EOFException var6) {
			return false;
		}
	}

}
