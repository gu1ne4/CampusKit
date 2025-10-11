package com.CampusKit.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;



@Entity
@Table(name= "borrowassets_tbl")

public class BorrowAssets {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	
	private String user_name;
	private String user_ID;
	private String reason;
	private String return_date;
	private String date_borrowed;
	private String asset_name;
	private int asset_quantity;
	
	@Transient
    private String status;
	
	
	public String getStatus() {
		return status;
	}



	public void setStatus(String status) {
		this.status = status;
	}



	public BorrowAssets(String status) {
		super();
		this.status = status;
	}



	public BorrowAssets(long id, String user_name, String user_ID, String reason, String return_date, String asset_name,
			int asset_quantity) {
		super();
		this.id = id;
		this.user_name = user_name;
		this.user_ID = user_ID;
		this.reason = reason;
		this.return_date = return_date;
		this.asset_name = asset_name;
		this.asset_quantity = asset_quantity;
	}


	
	public long getId() {
		return id;
	}



	public void setId(long id) {
		this.id = id;
	}



	public String getUser_name() {
		return user_name;
	}



	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}



	public String getUser_ID() {
		return user_ID;
	}



	public void setUser_ID(String user_ID) {
		this.user_ID = user_ID;
	}



	public String getReason() {
		return reason;
	}



	public void setReason(String reason) {
		this.reason = reason;
	}



	public String getReturn_date() {
		return return_date;
	}



	public void setReturn_date(String return_date) {
		this.return_date = return_date;
	}


	public String getDate_borrowed() {
	    return date_borrowed;
	}

	public void setDate_borrowed(String date_borrowed) {
	    this.date_borrowed = date_borrowed;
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



	public BorrowAssets() {
	 }
	
	
	
}
