public class MultivitaminFactory extends VitaminFactory {

    @Override
    protected Vitamin createVitamin() {
        return new Multivitamin();
    }
}
