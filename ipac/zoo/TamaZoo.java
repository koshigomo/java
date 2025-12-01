package ipac.zoo;

import java.util.ArrayList;
import java.util.Iterator;
import ipac.zoo.animal.InterfaceAnimal;

public class TamaZoo {

    ArrayList<InterfaceAnimal> cage = new ArrayList<InterfaceAnimal>();

    public void addAnimal(InterfaceAnimal animal) {
        cage.add(animal);
    }

    public void meal() {
        Iterator<InterfaceAnimal> iterator = cage.iterator();
        while (iterator.hasNext()) {
            InterfaceAnimal animal = iterator.next();
            animal.eat();
        }
    }
}