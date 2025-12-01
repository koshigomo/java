import java.util.*;

public class SetEx{
    public static void main(String[] args) {
        //HashSetのインスタンス生成
        Set<String> fruits = new HashSet<String>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grape");
        fruits.add("Peach");

        //すべての要素を表示
        for(String fruit:fruits){
            System.out.println(fruit);
        }
        //ハッシュコードを求める
        System.out.println("apple".hashCode());
        System.out.println("Banana".hashCode());
        System.out.println("Banana".hashCode());

        //TreeSetの例
        Set<Integer> numbers = new TreeSet<Integer>();

        numbers.add(3);
        numbers.add(1);
        numbers.add(2);

        for(Integer number:numbers){
            System.out.println(number);
        }
        //Iterator
        Iterator<String>iter = fruits.iterator();

        while(iter.hasNext()){
            System.out.println(iter.next());
        }
    }

}