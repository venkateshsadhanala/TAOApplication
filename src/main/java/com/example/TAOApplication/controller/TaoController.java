package com.example.TAOApplication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TAOApplication.dao.Tao;
import com.example.TAOApplication.service.TaoServiceImpl;

@RestController
@RequestMapping("/tao")
public class TaoController {

	@Autowired
	private TaoServiceImpl impl;

	@PostMapping("/posting")
	public ResponseEntity<Tao> crateData(@RequestBody Tao tao) {
		Tao crateData = impl.crateData(tao);
		return new ResponseEntity<Tao>(crateData, HttpStatus.OK);
	}

	@GetMapping("getting/{id}")
	public ResponseEntity<Tao> getDataById(@PathVariable int id) {
		Tao dataById = impl.getDataById(id);
		return new ResponseEntity<Tao>(dataById, HttpStatus.OK);
	}

	@GetMapping("getall")
	public List<Tao> getallData() {
		List<Tao> getallData = impl.getallData();
		return getallData;
	}

	@PutMapping("/putting/{id}")
	public ResponseEntity<Tao> updateData(@RequestBody Tao tao, @PathVariable int id) {
		Tao updateData = impl.updateData(tao, id);
		return new ResponseEntity<Tao>(updateData, HttpStatus.OK);
	}

	@DeleteMapping("delete")
	public void deleteData(@PathVariable int id) {
		impl.deleteData(id);
	}
}
