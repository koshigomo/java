class Keisan{
    void syori(int price){
        int zeigaku=getZeigaku(price);
        showZeigaku(zeigaku);
    }
    int getZeigaku(int price){
        int zeigaku=(int)(price*1.05);
        return zeigaku;
    }
    void showZeigaku(int zeigaku){
        System.out.println(zeigaku);
    }
}
class Sample{
    public static void main(String[] args) {
        Keisan ke=new Keisan();
        ke.syori(95000);
    }
}