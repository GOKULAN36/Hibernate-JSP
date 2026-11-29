package com.CarPack;

import jakarta.persistence.Embeddable;

@Embeddable
public class Engine {

	String Brand;
	
	int CC;

	public String getBrand() {
		return Brand;
	}

	public void setBrand(String brand) {
		Brand = brand;
	}

	public int getCC() {
		return CC;
	}

	public void setCC(int cC) {
		CC = cC;
	}
	
}
