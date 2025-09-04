package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.entity.Train;

@Service
public class MMTtrainImpl implements MMTtrainService {
	@Autowired
	RestTemplate template;

	@Override
	public ResponseEntity<List> getAll() {
		ResponseEntity<List> responseEntity = template.getForEntity("http://localhost:8080/trains", List.class);
//List<Train>l 	=(List<Train>)  responseEntity.getBody();
		return responseEntity;
	}

}
