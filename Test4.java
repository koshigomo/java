import java.io.*; //java.io.パッケージをインポート
class MyStringWriter{ //MyStringWriterクラス
    //FileWriterクラスのwrite()をオーバーライド(IOExceptionとExceptionをthrows宣言)
        void write(String str)throws IOException,Exception{ 
            //FileWriterクラスをインスタンス化
            //参照型変数はf,引数にtest.txtを入れる
        FileWriter f = new FileWriter("test.txt");
        //参照型変数fでwrite()を呼び出す
        //参照型変数fでclose()を呼び出す
        f.write(str);f.close();
    }
}
class Test30A{ //Test30Aクラス
    public static void main(String[] args) { //メインメソッド
        //MyStringWriterクラスをインスタンス化
        //参照型変数はm
        MyStringWriter m = new MyStringWriter();
        try{ //try句
            m.write("Good Morning");//例外が発生する可能性のある処理
        } catch(IOException e){//catch句　引数にIOException型のeをとる
            System.out.println("IO関係のエラーです");//回復処理
        } catch(Exception e){//catch句 引数にexception型のeをとる
            e.printStackTrace();//参照型変数eでprintStakeTrace()を呼ぶ
        }
    }
}