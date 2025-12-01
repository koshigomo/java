class ShowIsa{

    int wallet(int X){
        return X*12;
    }
}
class sample{
    public static void main(String[] args) {
        ShowIsa s=new ShowIsa();
        int income=s.wallet(280000);
        System.out.println(income);
    }
}