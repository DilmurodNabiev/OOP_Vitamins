package factory;

import model.Vitamin;
import model.VitaminC;

public class VitaminCFactory extends VitaminFactory {

    @Override
    protected Vitamin createVitamin() {
        return new VitaminC();
    }
}
