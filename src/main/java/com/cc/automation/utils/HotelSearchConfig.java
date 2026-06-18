package com.cc.automation.utils;

import com.cc.automation.base.ConfigReader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class HotelSearchConfig {

    private static final String DEFAULT_FALLBACK_DESTINATIONS =
            "Mumbai,Delhi,Bengaluru,Chennai,Pune,Hyderabad,Goa,Jaipur,Faridabad,Noida";

    private HotelSearchConfig() {
    }

    public static int getMaxRetries() {
        return getInt("hotel.search.max.retries", 5);
    }

    public static int getHotelSelectionMaxRetries() {
        return getInt("hotel.hotel.selection.max.retries", 8);
    }

    public static int getRoomSelectionMaxRetries() {
        return getInt("hotel.room.selection.max.retries", 5);
    }

    public static int getCheckInDaysOffset() {
        return getInt("hotel.checkin.days.offset", 1);
    }

    public static int getCheckOutDaysAfterCheckIn() {
        return getInt("hotel.checkout.days.after.checkin", 1);
    }

    public static String getRandomDestinationExcluding(String currentDestination) {
        List<String> destinations = parseDestinations(
                getString("hotel.search.fallback.destinations", DEFAULT_FALLBACK_DESTINATIONS));
        List<String> candidates = new ArrayList<>();
        for (String destination : destinations) {
            if (currentDestination == null
                    || !destination.equalsIgnoreCase(currentDestination.trim())) {
                candidates.add(destination);
            }
        }
        if (candidates.isEmpty()) {
            candidates.addAll(destinations);
        }
        return candidates.get(new Random().nextInt(candidates.size()));
    }

    private static List<String> parseDestinations(String destinationsValue) {
        List<String> destinations = new ArrayList<>();
        for (String part : destinationsValue.split(",")) {
            String value = part.trim();
            if (!value.isEmpty()) {
                destinations.add(value);
            }
        }
        if (destinations.isEmpty()) {
            destinations.addAll(Arrays.asList("Mumbai", "Delhi", "Bengaluru", "Chennai", "Pune"));
        }
        return destinations;
    }

    private static int getInt(String key, int defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = ConfigReader.get(key);
        }
        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private static String getString(String key, String defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            value = ConfigReader.get(key);
        }
        return (value == null || value.trim().isEmpty()) ? defaultValue : value.trim();
    }
}
