package decorator;

import model.Vitamin;

public abstract class BoosterDecorator extends Vitamin {

    private final Vitamin wrapped;
    private final String boosterName;
    private final double boosterPrice;

    protected BoosterDecorator(Vitamin wrapped, String name, double price) {
        super(wrapped.getName(), wrapped.getPrice());
        this.wrapped = wrapped;
        this.boosterName = name;
        this.boosterPrice = price;
    }

    @Override
    public String getName() {
        return wrapped.getName();
    }

    @Override
    public double getPrice() {
        return wrapped.getPrice() + boosterPrice;
    }

    @Override
    public String getDescription() {
        return wrapped.getDescription() + " + " + boosterName;
    }

    @Override
    public String getBenefit() {
        return wrapped.getBenefit() + ", " + getExtraBenefit();
    }

    @Override
    public boolean contains(String booster) {
        return boosterName.equalsIgnoreCase(booster) || wrapped.contains(booster);
    }

    public boolean isAllowed() {
        return true;
    }

    protected abstract String getExtraBenefit();
}
