package es.tatai.obolus.back.application.controller.prediction;

import es.tatai.obolus.back.domain.model.TrainModelsResult;
import es.tatai.obolus.back.domain.use_case.transaction.TrainModelsUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PredictionControllerTest {

	@InjectMocks
	private PredictionController controller;

	@Mock
	private TrainModelsUseCase trainModelsUseCase;

	@Test
	void given_train_request_then_execute_use_case() {
		when(this.trainModelsUseCase.execute()).thenReturn(new TrainModelsResult(0, 0));

		this.controller.train();

		verify(this.trainModelsUseCase).execute();
	}

	@Test
	void given_training_result_then_return_mapped_response() {
		when(this.trainModelsUseCase.execute()).thenReturn(new TrainModelsResult(14, 8));

		ResponseEntity<TrainModelsResponse> response = this.controller.train();

		assertEquals(200, response.getStatusCode().value());
		assertEquals(new TrainModelsResponse(14, 8), response.getBody());
	}

}
