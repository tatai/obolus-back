package es.tatai.obolus.back.domain.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;

import java.io.IOException;
import java.util.List;

public interface PredictionService {

	NameLabelPredictionResult name(String text) throws IOException;

	List<CategoryLabelPrediction> category(String nameLabel) throws IOException;

}
