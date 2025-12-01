class kaiin{
    //インスタンス変数,フィールド
    String name;
    int money;

    //引数を持たないコンストラクタ
    kaiin(String string, int i){}

    //メソッド
    void show(){
        System.out.println(name+"--"+money);     //show()メソッドの処理定義
    }

    public void printInfo() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'printInfo'");
    }

    public static void printInfo2(String name2, int money2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'printInfo2'");
    }

}
class test{
    public static void main(String[] args) {
        //kaiinクラスからインスタンスを二つ作成
        kaiin k1=new kaiin();              //k1は参照型の変数
        kaiin k2=new kaiin();              //k2は参照型の変数

        //インスタンス内に作成されたインスタンス変数にデータを格納
        k1.name="tanaka";
        k1.money=100000;
        k2.name="yoshida";
        k2.money=150000;

        //インスタンスを通してインスタンスメソッドを実行
        k1.show();
        k2.show();
    }
}