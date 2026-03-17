package es.tatai.obolus.back.infrastructure.api;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface PredictionApi {

	@POST("/transactions/name/predict")
	Call<PredictNameResponse> name(@Body PredictNamePayload payload);

	@POST("/transactions/category/predict")
	Call<PredictCategoryResponse> category(@Body PredictCategoryPayload payload);

	@POST("/models/name")
	Call<TrainNameResponse> trainName(@Body TrainNamePayload payload);

	@POST("/models/category")
	Call<TrainCategoryResponse> trainCategory(@Body TrainCategoryPayload payload);

}
