package command;

import decorator.BoosterDecorator;
import model.Order;
import model.Vitamin;

public class AddBoosterCommand implements Command {

    private final Order order;
    private final BoosterDecorator booster;
    private Vitamin previous;

    public AddBoosterCommand(Order order, BoosterDecorator booster) {
        this.order = order;
        this.booster = booster;
    }

    @Override
    public void execute() {
        previous = order.getVitamin();
        order.setVitamin(booster);
    }

    @Override
    public void undo() {
        order.setVitamin(previous);
    }
}
