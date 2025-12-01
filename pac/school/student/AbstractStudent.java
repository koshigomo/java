package pac.school.student;

public abstract class AbstractStudent {

    private String name;

    public AbstractStudent(String name){
        this.name = name;
    }

    public abstract void eat();
    public void sleep(){
        System.out.println("情報処理科");
    }
    public String getName(){
        return name;
    }
}
