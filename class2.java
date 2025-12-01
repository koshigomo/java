class Kaiin{//クラス名kaiin
    String name; //String型のインスタンス変数nameを宣言
    int money; //int型のインスタンス変数moneyを宣言
    Kaiin(String s,int i){//引数にString型の変数s,int型の変数iを持つコンストラクタ
        name=s;//sをインスタンス変数nameへ格納
        money=i;//iをインスタンス変数moneyへ格納
    }
    void printInfo(){//戻り値、引数なしのprintInfoメソッド
        System.out.println("インスタンスメソッド:"+name+"-"+money);
    }   //インスタンスメソッド:name-moneyを表示
    static void printInfo2(String s,int i){//戻り値なし、引数ありでString型の変数s,int型の変数iをもつprintInfo2メソッド
        System.out.println("クラスメソッド:"+s+"-"+i);
    }   //クラスメソッド:S-iを表示
}
class Test{
    public static void main(String[] args) {  //引数にtanaka,8000を入れていインスタンスを生成
        Kaiin k=new Kaiin("tanaka",8000); //参照型変数kを宣言し、Kaiinクラスのコンストラクタを呼び出す
        k.printInfo(); //参照型変数kでprintInfoメソッドを呼び出す

        Kaiin.printInfo2(k.name,k.money);//クラスメソッドprintInfoを呼び出し、引数に参照型変数のnameとmoneyを入れる
    }
}