package es.tatai.accounting.back.infrastructure.api;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface PredictionApi {

	@POST("/transactions/name/predict")
	Call<PredictNameResponse> name(@Body PredictNamePayload payload);

	@POST("/transactions/category/predict")
	Call<PredictCategoryResponse> category(@Body PredictCategoryPayload payload);

}
