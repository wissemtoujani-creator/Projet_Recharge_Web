package com.enit.entities;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "RESERVATION")
public class Reservation implements Serializable {

	private static final long serialVersionUID = 1L;
	private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idReservation")
	private Integer idReservation;

	@ManyToOne(optional = false)
	@JoinColumn(name = "idBorne", nullable = false, columnDefinition = "CHAR(4)", foreignKey = @ForeignKey(name = "fk_reservation_borne"))
	private Borne borne;

	@ManyToOne(optional = false)
	@JoinColumn(name = "immat", nullable = false, foreignKey = @ForeignKey(name = "fk_reservation_vehicule"))
	private Vehicule vehicule;

	@Column(nullable = false)
	private LocalDateTime dateheuredebut;

	@Column(nullable = false)
	private LocalDateTime dateheurefin;

	public Reservation() {
		super();
	}

	public Reservation(Borne borne, Vehicule vehicule, LocalDateTime dateheuredebut, LocalDateTime dateheurefin) {
		super();
		this.borne = borne;
		this.vehicule = vehicule;
		this.dateheuredebut = dateheuredebut;
		this.dateheurefin = dateheurefin;
	}

	public Integer getIdReservation() {
		return idReservation;
	}

	public void setIdReservation(Integer idReservation) {
		this.idReservation = idReservation;
	}

	public Borne getBorne() {
		return borne;
	}

	public void setBorne(Borne borne) {
		this.borne = borne;
	}

	public Vehicule getVehicule() {
		return vehicule;
	}

	public void setVehicule(Vehicule vehicule) {
		this.vehicule = vehicule;
	}

	public LocalDateTime getDateheuredebut() {
		return dateheuredebut;
	}

	public void setDateheuredebut(LocalDateTime dateheuredebut) {
		this.dateheuredebut = dateheuredebut;
	}

	public LocalDateTime getDateheurefin() {
		return dateheurefin;
	}

	public void setDateheurefin(LocalDateTime dateheurefin) {
		this.dateheurefin = dateheurefin;
	}

	// Proprietes calculees pour les JSP (non enregistrees en base)

	public String getDebutAffiche() {
		return dateheuredebut.format(FORMAT);
	}

	public String getFinAffichee() {
		return dateheurefin.format(FORMAT);
	}

	public String getStatut() {
		LocalDateTime maintenant = LocalDateTime.now();
		if (dateheuredebut.isAfter(maintenant)) {
			return "À venir";
		}
		return dateheurefin.isAfter(maintenant) ? "En cours" : "Terminée";
	}

	/** Vrai si la borne reservee est hors service alors que la reservation n'est pas terminee. */
	public boolean isAVerifier() {
		return dateheurefin.isAfter(LocalDateTime.now()) && !"Fonctionnel".equals(borne.getEtat());
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(idReservation);
	}

	@Override
	public boolean equals(Object obj) {
		return obj instanceof Reservation && idReservation != null
				&& idReservation.equals(((Reservation) obj).getIdReservation());
	}

	@Override
	public String toString() {
		return "Reservation [idReservation=" + idReservation + ", borne=" + borne + ", vehicule=" + vehicule
				+ ", dateheuredebut=" + dateheuredebut + ", dateheurefin=" + dateheurefin + "]";
	}
}
