package decorator;

import model.Vitamin;

public class CalciumBooster extends BoosterDecorator {

    public CalciumBooster(Vitamin wrapped) {
        super(wrapped, "Calcium", 2.00);
    }

    @Override
    protected String getExtraBenefit() {
        return "strengthens bones";
    }

    @Override
    public boolean isAllowed() {
        return !contains("Iron");
    }
}
