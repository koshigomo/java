class Music{
    String name;

    //setter getter
    void setName(String s){
        name = s;
    }
    String getName(){
        return name;
    }
    //setter getter 呼び出し
    void playMusic(String s){
        //メソッドを通して呼び出す際に、参照型変数の記述は必要ない
        setName(s);
        System.out.println("現在"+getName()+"を再生中です");
    }
}

class Test{
    public static void main(String[] args) {
        Music m=new Music();
        m.playMusic("アイドル");
    }
}