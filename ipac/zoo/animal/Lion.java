package ipac.zoo.animal;

public class Lion implements InterfaceAnimal {

    private String _name;

    public Lion(String name) {
        _name = name;
    }

    public void eat() {
        System.out.println("ライオンの" + _name + "は肉をガシガシ食べます");
    }
}