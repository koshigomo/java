package ipac.zoo.animal;

public class Tapir implements InterfaceAnimal {
    private String _name;

    public Tapir(String name) {
        _name = name;
    }

    @Override
    public void eat() {
        System.out.println("バクの" + _name + "は夢をむしゃむしゃ食べます");
    }
}