class Kaiin{ //クラス名　kaiin
    String name; //String型のインスタンス変数
    int money; //int型のインスタンス変数
    Kaiin(String s,int i){ //引数にString int型の変数s,iを持つコンストラクタ
        name=s; //sをインスタンス変数nameへ格納
        money=i; //iをインスタンス変数moneyへ格納
    }
    void printInfo(){ //戻り値、引数なしのprintInfoメソッド
        System.out.println("インスタンスメソッド:"+name+"-"+money);//インスタンスメソッド: name-moneyを表示
    }

    static void printInfo2(String s,int i){//戻り値なし、引数ありのString型の変数s,int型の変数iを持つprintInfo2メソッド
        System.out.println("クラスメソッド:"+s+"-"+i);//クラスメソッド s-iを表示
    }
}
class Test{
    public static void main(String[] args) {
        kaiin k=new kaiin("tanaka",8000);//参照型変数kを宣言し
        k.printInfo();
        kaiin.printInfo2(k.name,k.money);
    }
}