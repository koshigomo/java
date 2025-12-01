package ipac.zoo.animal;

public class Mol implements InterfaceAnimal {
    private String _name;

    public Mol(String name) {
        _name = name;
    }

    @Override
    public void eat() {
        System.out.println("モルモットの" + _name + "は草をもしゃもしゃたべます");
    }
}
