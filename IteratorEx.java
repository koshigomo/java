import java.util.*;
class IteratorEx{
    public static void main(String[] args) {
        int[] numbers = {19,28,37};
        //通常のfor文を使って、各要素の十の位
        for(int i = 0;i < numbers.length;i++){
            int tens  = (numbers[i] / 10) % 10;
            System.out.println(tens);
        }
        //拡張for文を使って、各要素の一の位を出力
        for(int number:numbers){
            int one =  number % 10;
            System.out.println(one);

        }
    
        List<String> langs = new ArrayList<String>();

        //"C", "Java", "Python", "JavaScript" を追加
        langs.add("C");
        langs.add("java");
        langs.add("Python");
        langs.add("JavaScript");
        //Iteratorを取得
        Iterator<String> iter = langs.iterator();

        while(iter.hasNext()){
            String name = iter.next();
        //Iteratorを使って、5文字未満の要素を削除
            if(name.length() >= 5){
                iter.remove();
            }
        }
        for(String name : langs){
            System.out.println(name);
        }
    }
}


        