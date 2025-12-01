import java.util.*;
public class ListEx{
    public static void main(String [] args){
    List<String> list = new ArrayList<String>();
    list.add("abc");
    list.add("ehi");
    list.add(1, "def");
    list.remove(1);
    list.set(0, "ABC");
    System.out.println(list.get(0)); // abc と表示される
    System.out.println(list.get(1)); // def と表示される
    for(String s :list){
        System.out.println(s);
    }
}
}