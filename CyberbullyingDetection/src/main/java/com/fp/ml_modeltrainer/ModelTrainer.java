package com.fp.ml_modeltrainer;

import weka.classifiers.trees.RandomForest;
import weka.core.Instances;

import weka.core.converters.ConverterUtils.DataSource;
public class ModelTrainer {
public static void main(String[]args)throws Exception {
	DataSource source=new DataSource("data/cyberbullying.csv");
	Instances dataset=source.getDataSet();
	dataset.setClassIndex(dataset.numAttributes()-1);
	
	RandomForest rf=new RandomForest();
	rf.buildClassifier(dataset);
	
	weka.core.SerializationHelper.write("models/cyber_model.model",rf);
	System.out.println("Model trained and saved to models/cyber_model.model");
}
}
