class Exam{
    String name;
    int score;
    String sex;
    String kamoku;
    int tanni;

    Exam(){}
}
class Sample{
    public static void main(String[] args) {
        Exam s=new Exam();
        s.name="井坂";
        s.score=98;
        s.sex="男";
        s.kamoku="kokugo";
        s.tanni=4;

        if(s.score>=60){
            System.out.println(s.name+s.sex+" "+s.score+"点　合格"+s.kamoku+s.tanni+"単位");
        }else{
            System.out.println(s.name+" "+s.score+"点　留年");
        }
    }
}