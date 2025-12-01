package ipac;

import ipac.zoo.TamaZoo;
import ipac.zoo.animal.*;

public class ZooTest {

    public static void main(String[] args) {
        TamaZoo zoo = new TamaZoo();

        zoo.addAnimal(new Lion("しょうじ"));
        zoo.addAnimal(new Tapir("アズリエル"));
        zoo.addAnimal(new Mol("観察対象"));
        zoo.meal();
    }
}