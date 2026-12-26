package com.example.TAOApplication.service;

import java.util.List;

import com.example.TAOApplication.dao.Tao;

public interface TaoService {

	public Tao crateData(Tao tao);

	public Tao getDataById(int id);

	public List<Tao> getallData();

	public Tao updateData(Tao tao, int id);

	public void deleteData(int id);
}
