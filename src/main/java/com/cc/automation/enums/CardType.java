package com.cc.automation.enums;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum CardType {

    BOB_SNAPDEAL_CO_BRAND("BOB-SNAPDEAL CO-BRAND", 0.16, 0.24),
    ETERNA("ETERNA", 0.12, 0.27);

    public final String uiLabel;
    public final double flightEarnPct;
    public final double hotelEarnPct;

    CardType(String uiLabel, double flightEarnPct, double hotelEarnPct) {
        this.uiLabel = uiLabel;
        this.flightEarnPct = flightEarnPct;
        this.hotelEarnPct = hotelEarnPct;
    }

    public int calculateFlightPoints(double price) {
        BigDecimal priceDecimal = new BigDecimal(String.valueOf(price));
        BigDecimal pct = BigDecimal.valueOf(flightEarnPct);
        BigDecimal result = priceDecimal.multiply(pct);
        return result.setScale(0, RoundingMode.HALF_UP).intValue();
    }

    public int calculateHotelPoints(double price) {
        BigDecimal p = new BigDecimal(String.valueOf(price));
        BigDecimal pct = new BigDecimal(String.valueOf(hotelEarnPct));
        BigDecimal result = p.multiply(pct);
        return result.setScale(0, RoundingMode.HALF_UP).intValue();
    }

    public static CardType fromUILabel(String uiLabel) {
        for (CardType type : CardType.values()) {
            if (type.uiLabel.equalsIgnoreCase(uiLabel)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No CardType for UI label: " + uiLabel);
    }
}
