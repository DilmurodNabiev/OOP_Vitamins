package decorator;

import model.Vitamin;

public class IronBooster extends BoosterDecorator {

    public IronBooster(Vitamin wrapped) {
        super(wrapped, "Iron", 3.00);
    }

    @Override
    protected String getExtraBenefit() {
        return "reduces tiredness";
    }

    @Override
    public boolean isAllowed() {
        return !contains("Calcium");
    }
}
