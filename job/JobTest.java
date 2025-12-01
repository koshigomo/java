import workman.*;
import tool.*;

public class JobTest {
    public static void main(String[] args) {
        WorkMan carpenter = new Carpenter("大工", new Hammer());
        WorkMan chef = new Chef("シェフ", new Pan());
        WorkMan doctor = new Doctor("医者", new syringe());

        carpenter.work();
        chef.work();
        doctor.work();
    }
}
