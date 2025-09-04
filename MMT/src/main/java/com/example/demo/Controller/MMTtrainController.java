package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Train;
import com.example.demo.service.MMTtrainService;

@RestController
public class MMTtrainController {
	@Autowired
	MMTtrainService service;

	@GetMapping("mmt/train")
	ResponseEntity<List> getAll() {
		ResponseEntity<List> responseEntity = service.getAll();
		return responseEntity;
	}
}
