public abstract class VitaminFactory {

    public Vitamin orderVitamin() {
        Vitamin vitamin = createVitamin();
        System.out.println("You selected " + vitamin.getName() + ": " + vitamin.getBenefit() + ".");
        return vitamin;
    }

    protected abstract Vitamin createVitamin();
}
