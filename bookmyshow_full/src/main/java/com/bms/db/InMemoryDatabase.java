package com.bms.db;
import java.util.*;

import com.bms.model.Booking;
import com.bms.model.Movie;
import com.bms.model.Show;
import com.bms.model.Theatre;
import com.bms.model.User;


public class InMemoryDatabase {

    public static Map<Integer, User> users = new HashMap<>();
    public static Map<Integer, Movie> movies = new HashMap<>();
    public static Map<Integer, Theatre> theatres = new HashMap<>();
    public static Map<Integer, Show> shows = new HashMap<>();
    public static Map<String, Booking> bookings = new HashMap<>();
}
