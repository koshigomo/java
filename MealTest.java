class Meal{
    String mainDish,riceBread,salad,soup,drink,dessert;
    Meal(String _mainDish,String _riceBread,String _salad,String _soup,String _drink,String _dessert){
       mainDish = _mainDish;
       riceBread = _riceBread;
       salad = _salad;
       soup = _soup;
       drink = _drink;
       dessert = _dessert;
    }
    void show(String p){
        System.out.println(p+"さんは"+mainDish+" "+riceBread+" "+salad+" "+soup+" "+drink+" "+dessert+"です");
    }
}
public class MealTest{
    public static void main(String[]args){
        Meal p1 = new Meal("ステーキ","ごはん","グリーンサラダ","味噌汁","オレンジ","プリン");
        Meal p2 = new Meal("ハンバーグ","パン","シーザーサラダ","コーンスープ","トマト","杏仁豆腐");
        Meal p3 = new Meal("からあげ","ナン","わかめサラダ","わかめスープ","グレープ","ゼリー");
        Meal p4 = new Meal("カレー","そば","大根サラダ","ミネストローネ","ジンジャー","メロン");
        p1.show("A");
        p2.show("B");
        p3.show("C");
        p4.show("D");
    }
}