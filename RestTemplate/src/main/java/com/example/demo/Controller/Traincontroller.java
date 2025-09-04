package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.TrainService;
import com.example.demo.entity.Train;

@RestController
public class Traincontroller {
	@Autowired
	TrainService service;

	@PostMapping("train")
	ResponseEntity addTrain(@RequestBody Train t) {
		service.saveTrain(t);
		return new ResponseEntity("train added", HttpStatus.CREATED);
	}

	@GetMapping("train/{id}")
	ResponseEntity getTrain(@PathVariable int tId) {
		Train t = service.getTrain(tId);
		return new ResponseEntity(t, HttpStatus.OK);
	}

	@GetMapping("trains")
	ResponseEntity getAllTrains() {
		List<Train> trains = service.getAll();
		if (trains.size() == 0) {
			return new ResponseEntity("0 trains are available", HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity(trains, HttpStatus.OK);
	}

	ResponseEntity deleteTrain(int tId) {
		service.deleteTrain(tId);
		return new ResponseEntity("train is deleted", HttpStatus.OK);
	}

}
