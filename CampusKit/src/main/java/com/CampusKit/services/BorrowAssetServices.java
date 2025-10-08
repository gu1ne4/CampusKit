package com.CampusKit.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CampusKit.models.BorrowAssets;
import com.CampusKit.repositories.BorrowAssetRepository;

@Service
public class BorrowAssetServices {
	@Autowired
	private BorrowAssetRepository bRepo;
	
	public List<BorrowAssets> getAll(){
		return bRepo.findAll();
	}
	
	public BorrowAssets createAsset(BorrowAssets newAsset) {
		return bRepo.save(newAsset);
	}
}
