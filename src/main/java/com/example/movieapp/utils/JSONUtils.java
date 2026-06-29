package com.example.movieapp.utils;

import com.example.movieapp.models.Booking;
import com.example.movieapp.models.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JSONUtils {

    
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String USERS_FILE = "src/main/resources/data/users.json";
    private static final String BOOKINGS_FILE = "src/main/resources/data/bookings.json";

    public static List<User> loadUsers() {
        try {
            File file = new File(USERS_FILE);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<User>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveUsers(List<User> users) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(USERS_FILE), users);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<Booking> loadBookings() {
        try {
            File file = new File(BOOKINGS_FILE);
            if (!file.exists()) return new ArrayList<>();
            return mapper.readValue(file, new TypeReference<List<Booking>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveBookings(List<Booking> bookings) {
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(BOOKINGS_FILE), bookings);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void addUser(User user) {
        List<User> users = loadUsers();
        users.add(user);
        saveUsers(users);
    }

    public static User findUserByUsername(String username) {
        return loadUsers().stream()
                .filter(u -> u.getUsername().equalsIgnoreCase(username))
                .findFirst()
                .orElse(null);
    }

    public static List<Booking> getUserBookings(String username) {
        return loadBookings().stream()
                .filter(b -> b.getUsername().equalsIgnoreCase(username))
                .collect(Collectors.toList());
    }

    public static void addBooking(Booking booking) {
        List<Booking> bookings = loadBookings();
        bookings.add(booking);
        saveBookings(bookings);
    }
    
   
}
