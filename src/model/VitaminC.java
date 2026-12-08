package model;

public class VitaminC extends Vitamin {

    public VitaminC() {
        super("Vitamin C", 8.50);
    }

    @Override
    public String getBenefit() {
        return "supports the immune system";
    }
}
