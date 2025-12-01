package pac.zoo.animal;

public class Mol extends AbstractAnimal{
    public Mol(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println("モルモットの"+getName()+"は草をもしゃもしゃたべます");
    }
}
