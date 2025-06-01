package edu.wgu.d387_sample_code.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sun.istack.NotNull;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "Room")
public class RoomEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;

	@NotNull
	private Integer roomNumber;

	@NotNull
	private Integer price;

	@Transient
    private Double priceCAD;
	@Transient
    private Double priceEUR;

	@OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
	private List<ReservationEntity> reservationEntityList;

	public RoomEntity() {
	}

	public RoomEntity(Integer roomNumber, Integer price) {
		this.roomNumber = roomNumber;
		this.price = price;
        
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getRoomNumber() {
		return roomNumber;
	}

	public void setRoomNumber(Integer roomNumber) {
		this.roomNumber = roomNumber;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(Integer price) {
		this.price = price;
	}

	@JsonProperty("priceCAD")
	public Double getPriceCAD() {
		if(this.price == null) return null;
		double deci = this.price * 1.38;
		return Math.round(deci * 100.00) / 100.00;
	}

	@JsonProperty("priceEUR")
	public Double getPriceEUR() {
		if(this.price == null) return null;
		double deci = this.price * .89;
		return Math.round(deci * 100.00) / 100.00;
	}


	public List<ReservationEntity> getReservationEntityList() {
		return reservationEntityList;
	}

	public void setReservationEntityList(List<ReservationEntity> reservationEntityList) {
		this.reservationEntityList = reservationEntityList;
	}

	public void addReservationEntity(ReservationEntity reservationEntity) {
		if (this.reservationEntityList == null) {
			this.reservationEntityList = new ArrayList<>();
		}

		this.reservationEntityList.add(reservationEntity);
	}


}