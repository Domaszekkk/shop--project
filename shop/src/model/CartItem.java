package model;

import java.util.List;

public record CartItem(Product product, long quantity, List<Configuration> chosenConfigurations) {
}