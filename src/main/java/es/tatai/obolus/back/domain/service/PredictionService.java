package es.tatai.obolus.back.domain.service;

import es.tatai.obolus.back.domain.model.CategoryLabelPrediction;
import es.tatai.obolus.back.domain.model.CategoryTrainingSample;
import es.tatai.obolus.back.domain.model.NameLabelPredictionResult;
import es.tatai.obolus.back.domain.model.NameTrainingSample;

import java.util.List;

public interface PredictionService {

	NameLabelPredictionResult name(String text);

	List<CategoryLabelPrediction> category(String nameLabel);

	int trainName(List<NameTrainingSample> samples);

	int trainCategory(List<CategoryTrainingSample> samples);

}
