package ipac;

import pac.school.TTC;
import pac.school.student.*;

public class StudentTest {
    public static void main(String[] args) {
        TTC ttc = new TTC();
        ttc.addStudent(new IPStudent("越雲"));
        ttc.addStudent(new EnvironmentStudent("阿部"));
        ttc.meal();
    }
}