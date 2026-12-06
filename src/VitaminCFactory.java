public class VitaminCFactory extends VitaminFactory {

    @Override
    protected Vitamin createVitamin() {
        return new VitaminC();
    }
}
