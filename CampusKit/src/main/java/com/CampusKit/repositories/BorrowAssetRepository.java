package com.CampusKit.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.CampusKit.models.BorrowAssets;

@Repository
public interface BorrowAssetRepository extends CrudRepository<BorrowAssets, Long>{
	
	//SELECT
	List<BorrowAssets> findAll();

}
