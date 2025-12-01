class ShowIsa{
String name;
void ShowIsa(String X){
    name=X;
    System.out.println(name);
    }
}
class sample{
    public static void main(String[] args) {
        ShowIsa s=new ShowIsa();
        //メソッドのコールと同時に引数を与える
        s.ShowIsa("井坂");
    }
}