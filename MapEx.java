import java.util.HashMap;
import java.util.Map;

class MapEx {
    public static void main(String[] args) {
        HashMap<String, String> library = new HashMap<String, String>();

        library.put("978-4061272743", "100万回生きたねこ");
        library.put("978-4297126858", "プロになるJava");
        library.put("978-4873115658", "リーダブルコード");


        System.out.println("現在の本リスト:");
        for (Map.Entry<String, String> entry : library.entrySet()) {
            System.out.println("ISBN: " + entry.getKey() + ", タイトル: " + entry.getValue());
        }

        String isbnToBorrow = "978-4297126858";
        if (library.containsKey(isbnToBorrow)) {              
            String borrowedBook = library.get(isbnToBorrow);  
            library.remove(isbnToBorrow);                    
            System.out.println("\n借りた本: " + borrowedBook);
        } else {
            System.out.println("\nその本は見つかりません！");
        }

        System.out.println("\n更新後の本リスト:");
        for (Map.Entry<String, String> entry : library.entrySet()) {
            System.out.println("ISBN: " + entry.getKey() + ", タイトル: " + entry.getValue());
        }
    }
}
