package com.cc.automation.utils;

import com.cc.automation.base.ConfigReader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public final class FlightSearchConfig {

    private static final String DEFAULT_FALLBACK_ROUTES =
            "DEL-HYD,BOM-DEL,BLR-DEL,DEL-BLR,AMD-HYD,BOM-HYD,DEL-BOM,HYD-BLR,DEL-AMD,BLR-HYD";

    private FlightSearchConfig() {
    }

    public static int getOneWayDepartureDays() {
        return getInt("flight.oneway.departure.days", 1);
    }

    public static int getRoundTripDepartureDays() {
        return getInt("flight.roundtrip.departure.days", 1);
    }

    public static int getRoundTripReturnDaysAfterDeparture() {
        return getInt("flight.roundtrip.return.days.after.departure", 1);
    }

    public static int getMaxRetries() {
        return getInt("flight.search.max.retries", 5);
    }

    public static String[] getRandomRouteExcluding(String currentFrom, String currentTo) {
        List<String[]> routes = parseRoutes(getString("flight.search.fallback.routes", DEFAULT_FALLBACK_ROUTES));
        List<String[]> candidates = new ArrayList<>();
        for (String[] route : routes) {
            if (!route[0].equalsIgnoreCase(currentFrom) || !route[1].equalsIgnoreCase(currentTo)) {
                candidates.add(route);
            }
        }
        if (candidates.isEmpty()) {
            candidates.addAll(routes);
        }
        return candidates.get(new Random().nextInt(candidates.size()));
    }

    private static List<String[]> parseRoutes(String routesValue) {
        List<String[]> routes = new ArrayList<>();
        for (String pair : routesValue.split(",")) {
            String[] parts = pair.trim().split("-");
            if (parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty()) {
                routes.add(new String[]{parts[0].trim().toUpperCase(), parts[1].trim().toUpperCase()});
            }
        }
        if (routes.isEmpty()) {
            routes.addAll(Arrays.asList(
                    new String[]{"DEL", "HYD"},
                    new String[]{"BOM", "DEL"},
                    new String[]{"BLR", "DEL"}
            ));
        }
        return routes;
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
