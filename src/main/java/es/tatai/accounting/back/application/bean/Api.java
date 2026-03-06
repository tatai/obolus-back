package es.tatai.accounting.back.application.bean;

import es.tatai.accounting.back.application.configuration.properties.ExternalServicesProperties;
import es.tatai.accounting.back.infrastructure.api.PredictionApi;
import es.tatai.accounting.back.infrastructure.vendor.okhttp.CorrelationTokenGenerator;
import es.tatai.accounting.back.infrastructure.vendor.okhttp.SimplifiedRequestLoggerInterceptor;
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
		OkHttpClient okHttpClient = new OkHttpClient.Builder()
			.addInterceptor(new SimplifiedRequestLoggerInterceptor(new CorrelationTokenGenerator(random)))
			.build();

		return new Retrofit.Builder()
			.baseUrl(externalServicesProperties.getPrediction().getHost())
			.client(okHttpClient)
			.addConverterFactory(JacksonConverterFactory.create())
			.build()
			.create(PredictionApi.class);
	}

}
