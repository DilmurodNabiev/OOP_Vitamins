package model;

public class Multivitamin extends Vitamin {

    public Multivitamin() {
        super("Multivitamin", 14.00);
    }

    @Override
    public String getBenefit() {
        return "covers daily vitamin needs";
    }
}
