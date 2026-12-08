package decorator;

import model.Vitamin;

import java.util.function.Function;

public enum BoosterOption {
    ZINC("Zinc", ZincBooster::new),
    IRON("Iron", IronBooster::new),
    CALCIUM("Calcium", CalciumBooster::new);

    private final String label;
    private final Function<Vitamin, BoosterDecorator> creator;

    BoosterOption(String label, Function<Vitamin, BoosterDecorator> creator) {
        this.label = label;
        this.creator = creator;
    }

    public String getLabel() {
        return label;
    }

    public BoosterDecorator wrap(Vitamin vitamin) {
        return creator.apply(vitamin);
    }
}
