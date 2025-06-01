package edu.wgu.d387_sample_code.model.response;

import edu.wgu.d387_sample_code.model.Links;

;

public class ReservableRoomResponse {

	private Long id;
	private Integer roomNumber;
	private Integer price;
	private Links links;
	private Double priceCAD;
	private Double priceEUR;
	
	public ReservableRoomResponse() {
		super();
	}
	
	public ReservableRoomResponse(Integer roomNumber, Integer price) {
		super();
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
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public Links getLinks() {
		return links;
	}
	public void setLinks(Links links) {
		this.links = links;
	}

	public Double getPriceCAD() {
		return priceCAD;
	}
	public void setPriceCAD(Double priceCAD) {
		this.priceCAD = priceCAD;
	}
	public Double getPriceEUR() {
		return priceEUR;
	}
	public void setPriceEUR(Double priceEUR) {
		this.priceEUR = priceEUR;
	}
}
