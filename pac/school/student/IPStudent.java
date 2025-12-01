package pac.school.student;

public class IPStudent extends AbstractStudent{

    public IPStudent(String name){
        super(name);
    }
    @Override
    public void eat(){
        System.out.println("情報処理科の"+getName()+"は進級です");
    }
}