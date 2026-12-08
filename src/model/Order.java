package model;

public class Order {

    private Vitamin vitamin;
    private PackSize packSize;

    public Order(Vitamin vitamin) {
        this.vitamin = vitamin;
        this.packSize = PackSize.SMALL;
    }

    public Vitamin getVitamin() {
        return vitamin;
    }

    public void setVitamin(Vitamin vitamin) {
        this.vitamin = vitamin;
    }

    public PackSize getPackSize() {
        return packSize;
    }

    public void setPackSize(PackSize packSize) {
        this.packSize = packSize;
    }

    public double getTotal() {
        return vitamin.getPrice() * packSize.getMultiplier();
    }

    public String getSummary() {
        return "Product: " + vitamin.getDescription() + System.lineSeparator()
                + "Pack size: " + packSize.getLabel() + System.lineSeparator()
                + "Benefits: " + vitamin.getBenefit() + System.lineSeparator()
                + String.format("Total: $%.2f", getTotal());
    }
}
