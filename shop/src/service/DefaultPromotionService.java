package service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
// domyślna implementacja promocji (kody rabatowe)
// przechowuje mapę kod -> procent zniżki
public class DefaultPromotionService implements PromotionService {
    private final Map<String, BigDecimal> discounts = new HashMap<>();

    public DefaultPromotionService() {
        discounts.put("CWEL20", new BigDecimal("0.20"));
        discounts.put("GIGACWEL90", new BigDecimal("0.90"));
    }

    @Override
    public BigDecimal applyDiscount(String code, BigDecimal total) {
        BigDecimal discount = discounts.get(code.trim().toUpperCase());
        if (discount == null) {
            return total;
        }
        return total.subtract(total.multiply(discount));
    }
}