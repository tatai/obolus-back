package es.tatai.accounting.back.infrastructure.service;

import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.NamePrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;
import es.tatai.accounting.back.domain.model.PlacePrediction;
import es.tatai.accounting.back.infrastructure.api.CategoryPredictionResponse;
import es.tatai.accounting.back.infrastructure.api.NamePredictionResponse;
import es.tatai.accounting.back.infrastructure.api.PlacePredictionResponse;
import es.tatai.accounting.back.infrastructure.api.PredictCategoryPayload;
import es.tatai.accounting.back.infrastructure.api.PredictCategoryResponse;
import es.tatai.accounting.back.infrastructure.api.PredictNamePayload;
import es.tatai.accounting.back.infrastructure.api.PredictNameResponse;
import es.tatai.accounting.back.infrastructure.api.PredictionApi;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import retrofit2.Call;
import retrofit2.Response;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LocalPredictionServiceTest {

	@Nested
	class Name {

		@InjectMocks
		private LocalPredictionService predictionService;

		@Mock
		private PredictionApi predictionApi;

		@Test
		void given_text_then_request_api() throws IOException {
			Call<PredictNameResponse> call = mock();
			when(this.predictionApi.name(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new PredictNameResponse(List.of(), List.of())));

			this.predictionService.name("::text::");

			verify(this.predictionApi.name(new PredictNamePayload("::text::")));
		}

		@Test
		void given_successful_name_response_then_return_mapped_result() throws IOException {
			Call<PredictNameResponse> call = mock();
			when(this.predictionApi.name(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new PredictNameResponse(
				Arrays.asList(
					new NamePredictionResponse("::name-label-1::", BigDecimal.valueOf(1.2)),
					new NamePredictionResponse("::name-label-2::", BigDecimal.valueOf(7.28)),
					new NamePredictionResponse("::name-label-3::", BigDecimal.valueOf(1.64))
				),
				Arrays.asList(
					new PlacePredictionResponse("::place-label-1::", BigDecimal.valueOf(8.37)),
					new PlacePredictionResponse("::place-label-2::", BigDecimal.valueOf(3.21))
				)
			)));

			NamePredictionResult result = this.predictionService.name("::text::");

			assertEquals(
				new NamePredictionResult(
					Arrays.asList(
						new NamePrediction("::name-label-1::", BigDecimal.valueOf(1.2)),
						new NamePrediction("::name-label-2::", BigDecimal.valueOf(7.28)),
						new NamePrediction("::name-label-3::", BigDecimal.valueOf(1.64))
					),
					Arrays.asList(
						new PlacePrediction("::place-label-1::", BigDecimal.valueOf(8.37)),
						new PlacePrediction("::place-label-2::", BigDecimal.valueOf(3.21))
					)
				),
				result
			);
		}

		@Test
		void given_error_name_response_then_return_empty_result() throws IOException {
			Call<PredictNameResponse> call = mock();
			when(predictionApi.name(new PredictNamePayload("::text::"))).thenReturn(call);
			when(call.execute()).thenReturn(Response.error(400, okhttp3.ResponseBody.create(null, "")));

			NamePredictionResult result = predictionService.name("::text::");

			assertEquals(List.of(), result.names());
			assertEquals(List.of(), result.places());
		}

		@Test
		void given_name_io_exception_then_rethrow() throws IOException {
			Call<PredictNameResponse> call = mock();
			when(predictionApi.name(new PredictNamePayload("::text::"))).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("connection refused"));

			assertThrows(IOException.class, () -> predictionService.name("::text::"));
		}
	}

	@Nested
	class Category {

		@InjectMocks
		private LocalPredictionService predictionService;

		@Mock
		private PredictionApi predictionApi;

		@Test
		void given_name_label_then_request_api() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new PredictCategoryResponse(List.of())));

			this.predictionService.category("::name-label::");

			verify(this.predictionApi.category(new PredictCategoryPayload("::name-label::")));
		}

		@Test
		void given_successful_category_response_then_return_mapped_list() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new PredictCategoryResponse(
				Arrays.asList(
					new CategoryPredictionResponse("::category-label-1::", BigDecimal.valueOf(1.2)),
					new CategoryPredictionResponse("::category-label-2::", BigDecimal.valueOf(7.28)),
					new CategoryPredictionResponse("::category-label-3::", BigDecimal.valueOf(1.64))
				)
			)));

			List<CategoryPrediction> result = this.predictionService.category("::name-label::");

			assertEquals(
				Arrays.asList(
					new CategoryPrediction("::category-label-1::", BigDecimal.valueOf(1.2)),
					new CategoryPrediction("::category-label-2::", BigDecimal.valueOf(7.28)),
					new CategoryPrediction("::category-label-3::", BigDecimal.valueOf(1.64))
				),
				result
			);
		}

		@Test
		void given_error_category_response_then_return_empty_list() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.error(500, okhttp3.ResponseBody.create(null, "")));

			List<CategoryPrediction> result = this.predictionService.category("::name-label::");

			assertEquals(List.of(), result);
		}

		@Test
		void given_category_io_exception_then_rethrow() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("timeout"));

			assertThrows(IOException.class, () -> this.predictionService.category("::name-label::"));
		}

	}
}
