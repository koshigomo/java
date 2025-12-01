class Tyuukan{
    static int goukei;
    int id;
    String name;
    int ryokin;
    int kaisuu;
    Tyuukan(int i,String n,int r,int k){
        id=i;
        name=n;
        ryokin=r;
        kaisuu=k;
    }
    void showAll(){
        System.out.println(id+"-"+name+"-"+ryokin+"-"+kaisuu);
    }
    int sell(int kazu){
        kaisuu=kazu;
        goukei+=ryokin*kaisuu;
        return ryokin*kaisuu;
    }
}
class Test{
    public static void main(String[] args) {
        Tyuukan ty=new Tyuukan(1,"井坂昭司",2500,14);
        ty.showAll();
        int pr=ty.sell(10);
        System.out.println("代金"+pr);
        pr=ty.sell(20);
        System.out.println("代金"+pr);
        System.out.println("合計"+Tyuukan.goukei);
    }
}