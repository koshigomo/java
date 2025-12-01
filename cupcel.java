class Member{
    private String name;
    private int count;
    //引数付きコンストラクタ
    public Member(String x){
        name=x;//インスタンス変数への格納
        count=0;//インスタンス変数への格納
    }
    //レンタル回数を出力するインスタンスメソッド
    public void printCount(){
        //インスタンス変数の内容を出力
        System.out.println(name+"のレンタル回数は"+count+"です");
    }
    //映画をレンタルするインスタンスメソッド
    public void rent(Movie movie){
        String title=movie.getTitle();//Movieインスタンスを通して名前を取得する
        System.out.println(name+"が"+title+"を"+"借ります");

        movie.setCount();//Movieインスタンスのインスタンスメソッドを呼び出して映画ごとのレンタル回数を加算

        count++;//メンバーごとのレンタル回数を1増加
    }
}
class Movie{
    private String title;//映画を格納するインスタンス変数
    private int count;//映画ごとのレンタル回数を格納するインスタンス変数
    private static int allCount;//全体のレンタル総回数を格納するクラス変数
    public Movie(String mtitle){
        title=mtitle;
        count=0;//映画ごとのレンタル回数は最初は0
    }
    //映画の情報を出力するインスタンスメソッド
    public String getTitle(){
        return title;
    }
    //レンタルの処理を行うインスタンスメソッド
    public void setCount(){
        count++;
        allCount++;
    }
    //映画ごとのレンタル回数を出力するインスタンスメソッド
    public void printCount(){
        System.out.println("タイトル"+title+",レンタル回数"+count);
    }
    //映画全体のレンタル回数合計を出力するクラスメソッド
    public static void printAllCount(){
        System.out.println("レンタル回数の合計"+allCount);
    }
}
class MovieRental{
    //メインメソッド
    public static void main(String[] args) {
        //コンストラクタを利用してインスタンス変数への値の格納
        Member member1=new Member("tanaka");
        Member member2=new Member("yoshida");
        //Movieインスタンスを生成
        Movie movie1=new Movie("アラジン");
        Movie movie2=new Movie("美女と野獣");

        member1.rent(movie1);//movie1を引数に渡す
        member2.rent(movie2);//movie2を引数に渡す
        member1.rent(movie2);//movie2を引数に渡す
        //Movieインスタンスごとのレンタル回数を出力する
        //インスタンスメソッドをよび出す
        movie1.printCount();
        member2.printCount();
        //movieクラスのレンタル回数の合計を出力するクラスメソッドを呼び出す
        Movie.printAllCount();
        //メンバーごとのレンタル回数を出力するインスタンスメソッドを呼び出す
        member1.printCount();
        member2.printCount();
    }
}