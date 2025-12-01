import java.util.*;

class ListLoopExample{
    public static void main(String[] args) {
        List<String> names = new ArrayList<String>();

        names.add("taro");
        names.add("ziro");
        names.add("saburo");

        for(String name : names){
            System.out.println(name);
        }


    Iterator<String> iter = names.iterator();

    while (iter.hasNext()) {
        String name = iter.next();
        System.out.println(name);
    }
    }
}