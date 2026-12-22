package com.enit.entities;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "CATEGORIE")
public class Categorie implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer num;

	@Column(length = 20, nullable = false)
	private String type;

	@Column(nullable = false)
	private Integer puissance;

	@Column(name = "prix_kwh", precision = 4, scale = 3, nullable = false)
	private BigDecimal prixKwh;

	public Categorie() {
		super();
	}

	public Categorie(String type, Integer puissance, BigDecimal prixKwh) {
		super();
		this.type = type;
		this.puissance = puissance;
		this.prixKwh = prixKwh;
	}

	public Integer getNum() {
		return num;
	}

	public void setNum(Integer num) {
		this.num = num;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getPuissance() {
		return puissance;
	}

	public void setPuissance(Integer puissance) {
		this.puissance = puissance;
	}

	public BigDecimal getPrixKwh() {
		return prixKwh;
	}

	public void setPrixKwh(BigDecimal prixKwh) {
		this.prixKwh = prixKwh;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(num);
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Categorie && num != null && num.equals(((Categorie) obj).getNum());
	}

	@Override
	public String toString() {
		return "Categorie [num=" + num + ", type=" + type + ", puissance=" + puissance + ", prixKwh=" + prixKwh + "]";
	}
}
