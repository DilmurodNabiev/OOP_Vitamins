package model;

public class VitaminD3 extends Vitamin {

    public VitaminD3() {
        super("Vitamin D3", 10.00);
    }

    @Override
    public String getBenefit() {
        return "keeps bones and teeth strong";
    }
}
