package model;

public enum ConfigurationType {
    RAM("RAM"),
    PROCESSOR("Processor"),
    COLOR("Color"),
    ACCESSORIES("Accessories"),
    SCREEN_SIZE("Screen Size");
    private final String name;

    ConfigurationType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}