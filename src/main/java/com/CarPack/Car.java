package com.CarPack;


import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Car {
		String name;
		@Id
		int num;
		@Embedded
		Engine e;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getNum() {
			return num;
		}
		public void setNum(int num) {
			this.num = num;
		}
		public Engine getE() {
			return e;
		}
		public void setE(Engine e) {
			this.e = e;
		}

	

}
