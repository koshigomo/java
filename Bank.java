class Test{
    public static void main(String[] args) {
        Bank b = new NihonBank();
        Bank m = new MizuhoBank();
        Bank r = new RisonaBank();

        Printer p = new Printer();

        p.print(b,10000,5);
        p.print(m,10000,5);
        p.print(r,10000,5);
    }
}
public interface Bank {
    public  int calculate(int money,int month);
    
}
//クライアント
class Printer{
    public void print(Bank b,int money,int month){
        int sum=b.calculate(money,month);
        System.out.println(sum);
    }
}
//サプライア
class NihonBank implements Bank{
    public int calculate(int money,int month){
        return (int)(money*month*1.01);
    }
}
//サプライア
class MizuhoBank implements Bank{
    public int calculate(int money,int month){
        return (int)(money*month*1.02);
    }
}
class RisonaBank implements Bank{
    public int calculate(int money,int month){
        return (int)(money*month*1.10);
    }
}