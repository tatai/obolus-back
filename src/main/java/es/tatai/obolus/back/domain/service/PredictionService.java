package es.tatai.obolus.back.domain.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;

import java.util.List;

public interface PredictionService {

	NameLabelPredictionResult name(String text);

	List<CategoryLabelPrediction> category(String nameLabel);

}
