package es.tatai.obolus.back.domain.service;

import es.tatai.obolus.back.domain.model.CategoryPrediction;
import es.tatai.obolus.back.domain.model.NamePredictionResult;

import java.io.IOException;
import java.util.List;

public interface PredictionService {

	NamePredictionResult name(String text) throws IOException;

	List<CategoryPrediction> category(String nameLabel) throws IOException;

}
