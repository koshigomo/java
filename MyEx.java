class Test{
    public static void main(String[] args) throws MyException {//main、MyExceptionをthrows宣言
        Store s = new Store();//storeクラスのインスタンス生成
        s.sell();//sell()メソッドの呼び出し
    }
}
class Store{//storeクラス
    //引数なし、戻り値なし、メソッド名はsell()
    //MyExceptionクラスをthrows宣言
    void sell() throws MyException{
        //例外の発生と表示
        System.out.println("例外の発生");
        try{
        //MyException型の例外用の変数eを宣言し、インスタンスを生成。引数には独自例外
        MyException e = new MyException("独自例外");
        //MyExceptionクラスの例外をスローする
        throw e;
        }catch(MyException e){
            //例外内容の表示
            e.printStackTrace();
        }
    }
}
class MyException extends Exception{//MyExceptionクラスのExceptionクラスを継承
    public MyException(String msg){//引数にString型のmsgをとるコンストラクタ
        super(msg);//スーパークラスのコンストラクタを呼ぶ
    }
}