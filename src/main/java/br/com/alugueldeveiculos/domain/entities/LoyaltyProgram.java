package br.com.alugueldeveiculos.domain.entities;

import java.math.BigDecimal;

public class LoyaltyProgram {
    private static final int POINTS_PER_REAL = 1;
    private static final BigDecimal BRONZE_DISCOUNT = BigDecimal.ZERO;
    private static final BigDecimal SILVER_DISCOUNT = new BigDecimal("0.05"); // 5%
    private static final BigDecimal GOLD_DISCOUNT = new BigDecimal("0.10"); // 10%

    public int calculatePoints(BigDecimal amountSpent) {
        return amountSpent.multiply(new BigDecimal(POINTS_PER_REAL)).intValue();
    }

    public BigDecimal calculateDiscount(int loyaltyPoints) {
        if (loyaltyPoints >= 3000) {
            return GOLD_DISCOUNT;
        } else if (loyaltyPoints >= 1000) {
            return SILVER_DISCOUNT;
        } else {
            return BRONZE_DISCOUNT;
        }
    }
}