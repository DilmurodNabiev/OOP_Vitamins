package factory;

import model.Vitamin;
import model.VitaminD3;

public class VitaminD3Factory extends VitaminFactory {

    @Override
    protected Vitamin createVitamin() {
        return new VitaminD3();
    }
}
