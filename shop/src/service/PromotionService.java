package service;

import java.math.BigDecimal;
// interfejs do obsługi promocji
// pozwala podmienić logikę rabatów bez zmiany reszty
public interface PromotionService {
    BigDecimal applyDiscount (String code, BigDecimal total);
}