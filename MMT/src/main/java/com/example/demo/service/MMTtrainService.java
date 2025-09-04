package com.example.demo.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Train;

@Service
public interface MMTtrainService {
	ResponseEntity getAll();
}
