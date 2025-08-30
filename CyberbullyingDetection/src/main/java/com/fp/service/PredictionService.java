package com.fp.service;

import java.io.File;

import org.apache.logging.log4j.CloseableThreadContext.Instance;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import weka.classifiers.Classifier;
import weka.core.DenseInstance;
import weka.core.Instances;
import weka.core.converters.CSVLoader;

@Service
public class PredictionService {
private Classifier model;
private Instances structure;
@PostMapping
public void init()throws Exception{
	model=(Classifier)weka.core.SerializationHelper.read("models/cyber_model.model");
	
	CSVLoader loader=new CSVLoader();
	loader.setSource(new File("data/cyberbullying.csv"));
	Instances data=loader.getDataSet();
    data.setClassIndex(data.numAttributes()-1);
	
	structure=new Instances(data,0);
}
public String predictCyberbullying(String text) throws Exception{
	weka.core.Instance instance=new DenseInstance(structure.numAttributes());
	instance.setDataset(structure);
	instance.setValue(0,text);
	double prediction =model.classifyInstance(instance);
	return structure.classAttribute().value((int) prediction);
}

}
