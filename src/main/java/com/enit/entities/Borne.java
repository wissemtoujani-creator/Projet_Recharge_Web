package com.enit.entities;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "BORNE")
public class Borne implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "idBorne", length = 4, columnDefinition = "CHAR(4)")
	private String idBorne;

	@Column(length = 20, nullable = false)
	private String etat;

	@ManyToOne(optional = false)
	@JoinColumn(name = "num", nullable = false, foreignKey = @ForeignKey(name = "fk_borne_categorie"))
	private Categorie categorie;

	public Borne() {
		super();
	}

	public Borne(String idBorne, String etat, Categorie categorie) {
		super();
		this.idBorne = idBorne;
		this.etat = etat;
		this.categorie = categorie;
	}

	public String getIdBorne() {
		return idBorne;
	}

	public void setIdBorne(String idBorne) {
		this.idBorne = idBorne;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}

	public Categorie getCategorie() {
		return categorie;
	}

	public void setCategorie(Categorie categorie) {
		this.categorie = categorie;
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(idBorne);
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Borne && idBorne != null && idBorne.equals(((Borne) obj).getIdBorne());
	}

	@Override
	public String toString() {
		return "Borne [idBorne=" + idBorne + ", etat=" + etat + ", categorie=" + categorie + "]";
	}
}
