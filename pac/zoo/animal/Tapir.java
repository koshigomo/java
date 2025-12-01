package pac.zoo.animal;

public class Tapir extends AbstractAnimal{
    public Tapir(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println("バクの"+getName()+"は夢をむしゃむしゃ食べます");
    }
}