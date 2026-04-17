package model;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class Product {
    private final String id;
    private final String name;
    private final BigDecimal basePrice;
    private final Map<ConfigurationType, List<Configuration>> availableConfigurations;

    public Product(String id,
                   String name,
                   ProductType productType,
                   BigDecimal basePrice,
                   Map<ConfigurationType, List<Configuration>> availableConfigurations,
                   long quantity) {

        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.availableConfigurations = availableConfigurations;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public Map<ConfigurationType, List<Configuration>> getAvailableConfigurations() {
        return availableConfigurations;
    }
}