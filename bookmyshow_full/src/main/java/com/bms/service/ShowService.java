package com.bms.service;

import java.util.List;
import java.util.stream.Collectors;

import com.bms.db.InMemoryDatabase;
import com.bms.model.Show;

public class ShowService {

    public List<Show> getShowsByMovie(String city, int movieId) {
        return (List<Show>) (InMemoryDatabase.shows.values().stream()
            .filter(s -> s.getTheatre().getCity().equals(city))
            .filter(s -> s.getMovie().getId() == movieId)
            .collect(Collectors.toList()));
    }
}

