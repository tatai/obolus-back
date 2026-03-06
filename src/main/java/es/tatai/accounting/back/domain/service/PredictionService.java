package es.tatai.accounting.back.domain.service;

import es.tatai.accounting.back.domain.model.CategoryPrediction;
import es.tatai.accounting.back.domain.model.NamePredictionResult;

import java.io.IOException;
import java.util.List;

public interface PredictionService {

	NamePredictionResult name(String text) throws IOException;

	List<CategoryPrediction> category(String nameLabel) throws IOException;

}
