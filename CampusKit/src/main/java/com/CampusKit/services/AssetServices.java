package com.CampusKit.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.CampusKit.models.Assets;
import com.CampusKit.repositories.AssetRepository;

@Service
public class AssetServices {
	@Autowired
	private AssetRepository aRepo;
	
	public List<Assets> getAll(){
		return aRepo.findAll();
	}
	
	public Assets createAsset(Assets newAsset) {
		return aRepo.save(newAsset);
	}
}
