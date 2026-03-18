package es.tatai.obolus.back.application.bean;

import es.tatai.obolus.back.application.configuration.properties.ExternalServiceProperties;
import es.tatai.obolus.back.application.configuration.properties.ExternalServicesProperties;
import es.tatai.obolus.back.infrastructure.api.PredictionApi;
import es.tatai.obolus.back.infrastructure.vendor.okhttp.CorrelationTokenGenerator;
import es.tatai.obolus.back.infrastructure.vendor.okhttp.SimplifiedRequestLoggerInterceptor;
import okhttp3.OkHttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.util.Random;

@Configuration
public class Api {

	@Bean
	public PredictionApi predictionApi(ExternalServicesProperties externalServicesProperties, Random random) {
		ExternalServiceProperties properties = externalServicesProperties.getPrediction();

		OkHttpClient okHttpClient = new OkHttpClient.Builder()
			.readTimeout(properties.getTimeoutSeconds(), java.util.concurrent.TimeUnit.SECONDS)
			.addInterceptor(new SimplifiedRequestLoggerInterceptor(new CorrelationTokenGenerator(random)))
			.build();

		return new Retrofit.Builder()
			.baseUrl(properties.getHost())
			.client(okHttpClient)
			.addConverterFactory(JacksonConverterFactory.create())
			.build()
			.create(PredictionApi.class);
	}

}
