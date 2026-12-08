package factory;

import model.Vitamin;

public abstract class VitaminFactory {

    public Vitamin orderVitamin() {
        Vitamin vitamin = createVitamin();
        System.out.println("You selected " + vitamin.getName() + ": " + vitamin.getBenefit() + ".");
        return vitamin;
    }

    public String getMenuLabel() {
        Vitamin sample = createVitamin();
        return String.format("%s ($%.2f)", sample.getName(), sample.getPrice());
    }

    protected abstract Vitamin createVitamin();
}
