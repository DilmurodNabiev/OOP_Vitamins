public abstract class Vitamin {

    private final String name;
    private final double price;

    protected Vitamin(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return name;
    }

    // A plain vitamin has no boosters; decorators override this.
    public boolean contains(String booster) {
        return false;
    }

    public abstract String getBenefit();
}
