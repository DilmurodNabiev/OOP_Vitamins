package factory;

import model.Multivitamin;
import model.Vitamin;

public class MultivitaminFactory extends VitaminFactory {

    @Override
    protected Vitamin createVitamin() {
        return new Multivitamin();
    }
}
