package com.fp.controller;

import java.util.Map;

import com.fp.CyberbullyingDetectionApplication;
import com.fp.service.PredictionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bully")
public class CyberbullyController {

    private final CyberbullyingDetectionApplication cyberbullyingDetectionApplication;
@Autowired
private PredictionService predictionService;

    CyberbullyController(CyberbullyingDetectionApplication cyberbullyingDetectionApplication) {
        this.cyberbullyingDetectionApplication = cyberbullyingDetectionApplication;
    }

@PostMapping("/predict")
public ResponseEntity<String>predict(@RequestBody Map<String, String>input){
	try {
		String text=input.get("text");
		String result=predictionService.predictCyberbullying(text);
		return ResponseEntity.ok(result);
	} 
	catch(Exception e) {
		return ResponseEntity.status(500).body("Prediction failed:"+e.getMessage());
	}
}
}
