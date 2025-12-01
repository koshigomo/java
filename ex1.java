class exam{
    String name;
    int score;
}
class sample{
    public static void main(String[] args) {
        exam s=new exam();
        s.name="井坂";
        s.score=50;

        if(s.score>=60){
            System.out.println(s.name+" "+s.score+"点　合格");
        }else{
            System.out.println(s.name+" "+s.score+"点　留年");
        }
    }
}
