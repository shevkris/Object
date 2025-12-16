package ru.stepup.payments;

enum SpiceLevel {
    VERY_SPICY("очень острый"),
    SPICY("острый"),
    NOT_SPICY("не острый");

    private final String description;

    SpiceLevel(String desc) {
        this.description = desc;
    }

    public String getDescription() {
        return description;
    }
}

class Sauce {
    private String name;
    private SpiceLevel spice;

    public Sauce(String name, SpiceLevel spice) {
        this.name = name;
        this.spice = spice;
    }

    @Override
    public String toString() {
        return "Соус " + name + ": " + spice.getDescription();
    }
}