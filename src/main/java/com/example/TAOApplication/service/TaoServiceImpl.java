package com.example.TAOApplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.TAOApplication.dao.Tao;
import com.example.TAOApplication.repo.TAORepo;

@Service
public class TaoServiceImpl implements TaoService {

	@Autowired
	private TAORepo repo;

	@Override
	public Tao crateData(Tao tao) {
		Tao save = repo.save(tao);
		return save;
	}

	@Override
	public Tao getDataById(int id) {
		Optional<Tao> byId = repo.findById(id);
		if (byId.isEmpty()) {
			throw new RuntimeException("data not found");
		}
		Tao tao = byId.get();
		return tao;
	}

	@Override
	public List<Tao> getallData() {
		List<Tao> all = repo.findAll();
		return all;
	}

	@Override
	public Tao updateData(Tao tao, int id) {
		Optional<Tao> byId = repo.findById(id);
		if (byId.isPresent()) {
			Tao tao2 = byId.get();

			if (tao.getName() != null && !(tao.getName().isEmpty())) {
				tao2.setName(tao.getName());
			}
			if (tao.getAddress() != null && !(tao.getAddress().isEmpty())) {
				tao2.setAddress(tao.getAddress());
			}
			if (tao.getEmail() != null && !(tao.getEmail().isEmpty())) {
				tao2.setEmail(tao.getEmail());
			}
			if (tao.getStreet() != null && !(tao.getStreet().isEmpty())) {
				tao2.setStreet(tao.getStreet());
			}
			if (tao.getVillage() != null && !(tao.getVillage().isEmpty())) {
				tao2.setVillage(tao.getVillage());
			}
			return repo.save(tao2);
		} else {
			throw new RuntimeException("data not found");
		}
	}

	@Override
	public void deleteData(int id) {
		repo.deleteById(id);

	}

}
