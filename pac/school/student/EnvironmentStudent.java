package pac.school.student;

public class EnvironmentStudent extends AbstractStudent{
    public EnvironmentStudent(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println("環境科の"+getName()+"は進級です");
    }
}