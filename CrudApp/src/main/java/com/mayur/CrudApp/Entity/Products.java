package com.mayur.CrudApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Products {

	public Products() {

	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pId;
	
	private String pName;
	private String pDescription;
	private double pPrice;
	private int pQuantity;
	
	public Integer getPId() {
		return pId;
	}
	public void setPId(Integer pId) {
		this.pId = pId;
	}
	public String getPName() {
		return pName;
	}
	public void setPName(String pName) {
		this.pName = pName;
	}
	public String getPDescription() {
		return pDescription;
	}
	public void setPDescription(String pDescription) {
		this.pDescription = pDescription;
	}
	public double getPPrice() {
		return pPrice;
	}
	public void setPPrice(double pPrice) {
		this.pPrice = pPrice;
	}
	public int getPQuantity() {
		return pQuantity;
	}
	public void setPQuantity(int pQuantity) {
		this.pQuantity = pQuantity;
	}
	public Products( Integer pId, String pName, String pDescription, double pPrice, int pQuantity) {
		super();
		this.pId =  pId;
		this.pName = pName;
		this.pDescription = pDescription;
		this.pPrice = pPrice;
		this.pQuantity = pQuantity;
	}
	@Override
	public String toString() {
		return "Products [pId=" + pId + ", pName=" + pName + ", pDescription=" + pDescription + ", pPrice=" + pPrice
				+ ", pQuantity=" + pQuantity + "]";
	}

	
	

}
