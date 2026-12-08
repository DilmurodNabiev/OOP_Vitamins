package decorator;

import model.Vitamin;

public class ZincBooster extends BoosterDecorator {

    public ZincBooster(Vitamin wrapped) {
        super(wrapped, "Zinc", 2.50);
    }

    @Override
    protected String getExtraBenefit() {
        return "helps wounds heal faster";
    }
}
