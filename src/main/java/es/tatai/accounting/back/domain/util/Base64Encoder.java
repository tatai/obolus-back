package es.tatai.accounting.back.domain.util;

import es.tatai.accounting.back.domain.exception.Base64EncodingException;
import lombok.RequiredArgsConstructor;

import java.util.Base64;

@RequiredArgsConstructor
public class Base64Encoder {

	private final Base64.Encoder encoder;
	private final Base64.Decoder decoder;

	public byte[] decode(String base64) throws Base64EncodingException {
		try {
			return this.decoder.decode(base64);
		} catch(IllegalArgumentException e) {
			throw new Base64EncodingException("Invalid base64 content", e);
		}
	}

	public String encode(byte[] data) throws Base64EncodingException {
		try {
			return this.encoder.encodeToString(data);
		} catch(IllegalArgumentException e) {
			throw new Base64EncodingException("Failed to encode data to base64", e);
		}
	}

}
