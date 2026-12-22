package com.enit.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "VEHICULE", uniqueConstraints = @UniqueConstraint(name = "uk_vehicule_proprietaire", columnNames = "proprietaire"))
public class Vehicule implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(length = 10)
	private String immat;

	@Column(length = 20, nullable = false)
	private String proprietaire;

	@Column(length = 15, nullable = false)
	private String marque;

	@Column(nullable = false)
	private Integer capacite;

	public Vehicule() {
		super();
	}

	public Vehicule(String immat, String proprietaire, String marque, Integer capacite) {
		super();
		this.immat = immat;
		this.proprietaire = proprietaire;
		this.marque = marque;
		this.capacite = capacite;
	}

	public String getImmat() {
		return immat;
	}

	public void setImmat(String immat) {
		this.immat = immat;
	}

	public String getProprietaire() {
		return proprietaire;
	}

	public void setProprietaire(String proprietaire) {
		this.proprietaire = proprietaire;
	}

	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public Integer getCapacite() {
		return capacite;
	}

	public void setCapacite(Integer capacite) {
		this.capacite = capacite;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(immat);
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Vehicule && immat != null && immat.equals(((Vehicule) obj).getImmat());
	}

	@Override
	public String toString() {
		return "Vehicule [immat=" + immat + ", proprietaire=" + proprietaire + ", marque=" + marque + ", capacite="
				+ capacite + "]";
	}
}
