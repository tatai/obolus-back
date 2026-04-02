package es.tatai.obolus.back.infrastructure.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryTrainingSample;
import es.tatai.obolus.back.domain.model.NameLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NameTrainingSample;
import es.tatai.obolus.back.domain.model.PlaceLabelPrediction;
import es.tatai.obolus.back.infrastructure.api.CategoryPredictionResponse;
import es.tatai.obolus.back.infrastructure.api.NamePredictionResponse;
import es.tatai.obolus.back.infrastructure.api.PlacePredictionResponse;
import es.tatai.obolus.back.infrastructure.api.PredictCategoryPayload;
import es.tatai.obolus.back.infrastructure.api.PredictCategoryResponse;
import es.tatai.obolus.back.infrastructure.api.PredictNamePayload;
import es.tatai.obolus.back.infrastructure.api.PredictNameResponse;
import es.tatai.obolus.back.infrastructure.api.PredictionApi;
import es.tatai.obolus.back.infrastructure.api.TrainCategoryPayload;
import es.tatai.obolus.back.infrastructure.api.TrainCategoryResponse;
import es.tatai.obolus.back.infrastructure.api.TrainCategorySamplePayload;
import es.tatai.obolus.back.infrastructure.api.TrainNameLabelsPayload;
import es.tatai.obolus.back.infrastructure.api.TrainNamePayload;
import es.tatai.obolus.back.infrastructure.api.TrainNameResponse;
import es.tatai.obolus.back.infrastructure.api.TrainNameSamplePayload;
import es.tatai.obolus.back.infrastructure.exception.ApiRequestException;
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
import java.util.Optional;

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

			verify(this.predictionApi).name(new PredictNamePayload("::text::"));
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

			NameLabelPredictionResult result = this.predictionService.name("::text::");

			assertEquals(
				new NameLabelPredictionResult(
					Arrays.asList(
						new NameLabelPrediction("::name-label-1::", BigDecimal.valueOf(1.2)),
						new NameLabelPrediction("::name-label-2::", BigDecimal.valueOf(7.28)),
						new NameLabelPrediction("::name-label-3::", BigDecimal.valueOf(1.64))
					),
					Arrays.asList(
						new PlaceLabelPrediction("::place-label-1::", BigDecimal.valueOf(8.37)),
						new PlaceLabelPrediction("::place-label-2::", BigDecimal.valueOf(3.21))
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

			NameLabelPredictionResult result = predictionService.name("::text::");

			assertEquals(List.of(), result.names());
			assertEquals(List.of(), result.places());
		}

		@Test
		void given_name_io_exception_then_wrap_as_api_request_exception() throws IOException {
			Call<PredictNameResponse> call = mock();
			when(predictionApi.name(new PredictNamePayload("::text::"))).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("connection refused"));

			assertThrows(ApiRequestException.class, () -> predictionService.name("::text::"));
		}
	}

	@Nested
	class TrainName {

		@InjectMocks
		private LocalPredictionService predictionService;

		@Mock
		private PredictionApi predictionApi;

		@Test
		void given_samples_then_request_api() throws IOException {
			Call<TrainNameResponse> call = mock();
			when(this.predictionApi.trainName(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new TrainNameResponse(2)));

			this.predictionService.trainName(List.of(
				new NameTrainingSample("::tx-text-1::", "::store-name::", Optional.of("::place-name::")),
				new NameTrainingSample("::tx-text-2::", "::merchant-name::", Optional.empty())
			));

			verify(this.predictionApi).trainName(new TrainNamePayload(List.of(
				new TrainNameSamplePayload(
					"::tx-text-1::",
					new TrainNameLabelsPayload("::store-name::", "::place-name::")
				),
				new TrainNameSamplePayload("::tx-text-2::", new TrainNameLabelsPayload("::merchant-name::", null))
			)));
		}

		@Test
		void given_successful_train_response_then_return_samples_count() throws IOException {
			Call<TrainNameResponse> call = mock();
			when(this.predictionApi.trainName(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new TrainNameResponse(5)));

			int result = this.predictionService.trainName(List.of(
				new NameTrainingSample("::tx-text-3::", "::label-a::", Optional.empty())
			));

			assertEquals(5, result);
		}

		@Test
		void given_error_train_response_then_return_zero() throws IOException {
			Call<TrainNameResponse> call = mock();
			when(this.predictionApi.trainName(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.error(503, okhttp3.ResponseBody.create(null, "")));

			int result = this.predictionService.trainName(List.of(
				new NameTrainingSample("::tx-text-4::", "::label-b::", Optional.of("::place-b::"))
			));

			assertEquals(0, result);
		}

		@Test
		void given_train_io_exception_then_wrap_as_api_request_exception() throws IOException {
			Call<TrainNameResponse> call = mock();
			when(this.predictionApi.trainName(any())).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("connection reset"));

			assertThrows(
				ApiRequestException.class, () -> this.predictionService.trainName(List.of(
					new NameTrainingSample("::tx-text-5::", "::label-c::", Optional.empty())
				))
			);
		}

	}

	@Nested
	class TrainCategory {

		@InjectMocks
		private LocalPredictionService predictionService;

		@Mock
		private PredictionApi predictionApi;

		@Test
		void given_samples_then_request_api() throws IOException {
			Call<TrainCategoryResponse> call = mock();
			when(this.predictionApi.trainCategory(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new TrainCategoryResponse(3)));

			this.predictionService.trainCategory(List.of(
				new CategoryTrainingSample("::merchant-a::", "::category-x::"),
				new CategoryTrainingSample("::merchant-b::", "::category-y::")
			));

			verify(this.predictionApi).trainCategory(new TrainCategoryPayload(List.of(
				new TrainCategorySamplePayload("::merchant-a::", "::category-x::"),
				new TrainCategorySamplePayload("::merchant-b::", "::category-y::")
			)));
		}

		@Test
		void given_successful_train_response_then_return_samples_count() throws IOException {
			Call<TrainCategoryResponse> call = mock();
			when(this.predictionApi.trainCategory(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.success(new TrainCategoryResponse(7)));

			int result = this.predictionService.trainCategory(List.of(
				new CategoryTrainingSample("::merchant-c::", "::category-z::")
			));

			assertEquals(7, result);
		}

		@Test
		void given_error_train_response_then_return_zero() throws IOException {
			Call<TrainCategoryResponse> call = mock();
			when(this.predictionApi.trainCategory(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.error(422, okhttp3.ResponseBody.create(null, "")));

			int result = this.predictionService.trainCategory(List.of(
				new CategoryTrainingSample("::merchant-d::", "::category-w::")
			));

			assertEquals(0, result);
		}

		@Test
		void given_train_io_exception_then_wrap_as_api_request_exception() throws IOException {
			Call<TrainCategoryResponse> call = mock();
			when(this.predictionApi.trainCategory(any())).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("socket closed"));

			assertThrows(
				ApiRequestException.class, () -> this.predictionService.trainCategory(List.of(
					new CategoryTrainingSample("::merchant-e::", "::category-v::")
				))
			);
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

			verify(this.predictionApi).category(new PredictCategoryPayload("::name-label::"));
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

			List<CategoryLabelPrediction> result = this.predictionService.category("::name-label::");

			assertEquals(
				Arrays.asList(
					new CategoryLabelPrediction("::category-label-1::", BigDecimal.valueOf(1.2)),
					new CategoryLabelPrediction("::category-label-2::", BigDecimal.valueOf(7.28)),
					new CategoryLabelPrediction("::category-label-3::", BigDecimal.valueOf(1.64))
				),
				result
			);
		}

		@Test
		void given_error_category_response_then_return_empty_list() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenReturn(Response.error(500, okhttp3.ResponseBody.create(null, "")));

			List<CategoryLabelPrediction> result = this.predictionService.category("::name-label::");

			assertEquals(List.of(), result);
		}

		@Test
		void given_category_io_exception_then_wrap_as_api_request_exception() throws IOException {
			Call<PredictCategoryResponse> call = mock();
			when(this.predictionApi.category(any())).thenReturn(call);
			when(call.execute()).thenThrow(new IOException("timeout"));

			assertThrows(ApiRequestException.class, () -> this.predictionService.category("::name-label::"));
		}

	}
}
