package com.CampusKit.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.CampusKit.models.Assets;

@Repository
public interface AssetRepository extends CrudRepository<Assets, Long>{
	
	//SELECT
	List<Assets> findAll();
}
