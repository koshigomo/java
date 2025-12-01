class Exam{
    String name;
    int score;

    Exam(){}
}
class Sample{
    public static void main(String[] args) {
        Exam s=new Exam();
        s.name= "井坂";
        s.score= 56;

        if(s.score>=60){
            System.out.println(s.name+" "+s.score+"点　合格");
        }else{
            System.out.println(s.name+" "+s.score+"点　留年");
        }
    }
}