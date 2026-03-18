package es.tatai.obolus.back.application.controller.prediction;

import es.tatai.obolus.back.domain.model.TrainModelsResult;
import es.tatai.obolus.back.domain.use_case.transaction.TrainModelsUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PredictionController {

	private final TrainModelsUseCase trainModelsUseCase;

	@PostMapping("/predictions/train")
	public ResponseEntity<TrainModelsResponse> train() {
		TrainModelsResult result = this.trainModelsUseCase.execute();
		return ResponseEntity.ok(new TrainModelsResponse(result.nameSamplesCount(), result.categorySamplesCount()));
	}

}
