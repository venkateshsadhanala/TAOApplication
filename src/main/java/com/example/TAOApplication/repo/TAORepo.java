package com.example.TAOApplication.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TAOApplication.dao.Tao;

@Repository
public interface TAORepo extends JpaRepository<Tao, Integer> {

}
