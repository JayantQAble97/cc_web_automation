package com.cc.automation.enums;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum CardType {

    Ashva("Ashva", 0.20, 0.24),
    Club_Vistara("Club Vistara", 0, 0.27),
    First_Private("First Private", 0.35, 0.3333),
    First_Earn("First Earn", 0, 0.32),
    Mayura("Mayura", 0.20, 0.3333),
    First_Wealth("First Wealth", 0, 0.32);

    public final String uiLabel;
    public final double flightEarnPct;
    public final double hotelEarnPct;

    CardType(String uiLabel, double flightEarnPct, double hotelEarnPct) {
        this.uiLabel = uiLabel;
        this.flightEarnPct = flightEarnPct;
        this.hotelEarnPct = hotelEarnPct;
    }

    public int calculateFlightPoints(double price) {
        BigDecimal normalizedPrice = new BigDecimal(String.valueOf(price))
                .divide(BigDecimal.valueOf(10000), 2, RoundingMode.HALF_UP);
        BigDecimal pct = BigDecimal.valueOf(flightEarnPct);
        BigDecimal result = normalizedPrice.multiply(pct);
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
