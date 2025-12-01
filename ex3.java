class exam{
    String name;
    int score;

    exam(String X,int Y){
        name=X;
        score=Y;
    }
}
class Sample{
    public static void main(String[] args) {
        exam s=new exam("Isaka",98);
        if(s.score>=60){
            System.out.println(s.name+" "+s.score+"点　合格");
        }else{
            System.out.println(s.name+" "+s.score+"点　留年");
        }
    }
}