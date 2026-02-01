package com.bms.model;
import java.time.LocalDateTime;
import java.util.*;

public class Show {
	
	private final Object lock = new Object();

    public Object getLock() {
        return lock;
    }
    private int id;
    private Movie movie;
    private Theatre theatre;
    private Screen screen;
    private long startTime;  // epoch/ms
    private Map<Integer, Seat> seatMap = new HashMap<>();

    public Show(int id, Movie movie, Theatre theatre, Screen screen, long startTime) {
        this.id = id;
        this.movie = movie;
        this.theatre = theatre;
        this.screen = screen;
        this.startTime = startTime;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public Theatre getTheatre() {
		return theatre;
	}

	public void setTheatre(Theatre theatre) {
		this.theatre = theatre;
	}

	public Screen getScreen() {
		return screen;
	}

	public void setScreen(Screen screen) {
		this.screen = screen;
	}

	public long getStartTime() {
		return startTime;
	}

	public void setStartTime(long startTime) {
		this.startTime = startTime;
	}

	public Map<Integer, Seat> getSeatMap() {
		return seatMap;
	}

	public void setSeatMap(Map<Integer, Seat> seatMap) {
		this.seatMap = seatMap;
	}

	

	
    
}
