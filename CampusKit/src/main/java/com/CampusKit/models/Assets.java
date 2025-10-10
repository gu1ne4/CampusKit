package com.CampusKit.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "assets_tbl")

public class Assets {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	private String asset_name;
	private int asset_quantity;
	private String asset_imglink;
	private String asset_category;
	
	 public Assets() {
	 }
	 
	public Assets(long id, String asset_name, int asset_quantity, String asset_imglink, String asset_category) {
		super();
		this.id = id;
		this.asset_name = asset_name;
		this.asset_quantity = asset_quantity;
		this.asset_imglink = asset_imglink;
		this.asset_category = asset_category;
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
	
	public String getAsset_imglink() {
		return asset_imglink;
	}

	public void setAsset_imglink(String asset_imglink) {
		this.asset_imglink = asset_imglink;
	}

	public int getAsset_quantity() {
		return asset_quantity;
	}

	public void setAsset_quantity(int asset_quantity) {
		this.asset_quantity = asset_quantity;
	}
	
	public String getAsset_category() {
		return asset_category;
	}

	public void setAsset_category(String asset_category) {
		this.asset_category = asset_category;
	}

	
}
