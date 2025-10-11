package com.CampusKit.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.CampusKit.models.History;

@Repository
public interface HistoryRepository extends CrudRepository<History, Long>{
	
	//SELECT
	List<History> findAll();

}
