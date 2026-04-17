package model;

import java.math.BigDecimal;

public record Configuration(ConfigurationType type, String name, BigDecimal price) {
}