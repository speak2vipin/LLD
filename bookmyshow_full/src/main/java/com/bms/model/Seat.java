package com.bms.model;


public class Seat {
    private int id;
    private SeatType type;
    private int row;
    private int col;
    private SeatStatus seatStatus = SeatStatus.AVAILABLE;
    
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public SeatType getType() {
		return type;
	}
	public void setType(SeatType type) {
		this.type = type;
	}
	public int getRow() {
		return row;
	}
	public void setRow(int row) {
		this.row = row;
	}
	public int getCol() {
		return col;
	}
	public void setCol(int col) {
		this.col = col;
	}
	public SeatStatus getSeatStatus() {
		return seatStatus;
	}
	public void setSeatStatus(SeatStatus seatStatus) {
		this.seatStatus = seatStatus;
	}
	
	

    // constructors, getters, setters
    
    
}
