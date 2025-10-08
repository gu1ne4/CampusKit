package com.CampusKit.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name= "borrowassets_tbl")

public class BorrowAssets {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String asset_name;
	private int asset_quantity;
	
	public BorrowAssets() {
	 }
	
	public BorrowAssets(long id, String asset_name, int asset_quantity) {
		super();
		this.id = id;
		this.asset_name = asset_name;
		this.asset_quantity = asset_quantity;
	}
	
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getAsset_name() {
		return asset_name;
	}
	public void setAsset_name(String asset_name) {
		this.asset_name = asset_name;
	}
	public int getAsset_quantity() {
		return asset_quantity;
	}
	public void setAsset_quantity(int asset_quantity) {
		this.asset_quantity = asset_quantity;
	}
	
	
	
}
