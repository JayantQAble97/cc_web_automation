package com.cc.automation.enums;

public enum SortType {
    PRICE_HIGH_TO_LOW("Price", "High to Low"),
    PRICE_LOW_TO_HIGH("Price", "Low to High"),
    DURATION_SHORTEST("Duration", "Shortest"),
    DURATION_LONGEST("Duration", "Longest"),
    DEPARTURE_EARLIEST("Depart", "Earliest"),
    DEPARTURE_LATEST("Depart", "Latest"),
    ARRIVAL_EARLIEST("Arrive", "Earliest"),
    ARRIVAL_LATEST("Arrive", "Latest"),
    AIRLINE_ASC("Airline", "Ascending"),
    AIRLINE_DESC("Airline", "Descending");

    private final String category;
    private final String order;

    SortType(String category, String order) {
        this.category = category;
        this.order = order;
    }

    public String getCategory() {
        return category;
    }

    public String getOrder() {
        return order;
    }

    @Override
    public String toString() {
        return category + " - " + order;
    }

    public enum FilterType {
        STOPS("Stops"),
        DEPARTURE("Depart"),
        ARRIVAL("Arrival"),
        AIRLINE("Airline");

        private final String displayName;

        FilterType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }
}