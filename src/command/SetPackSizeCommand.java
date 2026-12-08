package command;

import model.Order;
import model.PackSize;

public class SetPackSizeCommand implements Command {

    private final Order order;
    private final PackSize newSize;
    private PackSize previousSize;

    public SetPackSizeCommand(Order order, PackSize newSize) {
        this.order = order;
        this.newSize = newSize;
    }

    @Override
    public void execute() {
        previousSize = order.getPackSize();
        order.setPackSize(newSize);
    }

    @Override
    public void undo() {
        order.setPackSize(previousSize);
    }
}
