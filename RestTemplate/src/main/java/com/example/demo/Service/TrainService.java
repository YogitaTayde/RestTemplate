package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.demo.Repository.TrainRepo;
import com.example.demo.entity.Train;

@Service
public class TrainService {
	@Autowired
	TrainRepo repo;

	public void saveTrain(Train t) {
		repo.save(t);
	}

	public Train getTrain(int id) {
		return repo.findById(id).get();
	}

	public void deleteTrain(int id) {
		repo.deleteById(id);
	}

	public List<Train> getAll() {
		return repo.findAll();
	}

	public void deleteAll() {
		repo.deleteAll();
	}

}
