package model;

public enum PackSize {
    SMALL("Small (30 capsules)", 1.0),
    MEDIUM("Medium (60 capsules)", 1.8),
    LARGE("Large (90 capsules)", 2.5);

    private final String label;
    private final double multiplier;

    PackSize(String label, double multiplier) {
        this.label = label;
        this.multiplier = multiplier;
    }

    public String getLabel() {
        return label;
    }

    public double getMultiplier() {
        return multiplier;
    }
}
