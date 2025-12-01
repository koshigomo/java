//import文
import java.util.*;

class SetExample{
    public static void main(String[] args) {
        //画像ファイルの拡張子を格納するためのHashSetを生成
        Set<String>imageExtensions = new HashSet<String>();
        //画像ファイルの拡張子を追加(".jpg",".png")
        imageExtensions.add(".jpg");
        imageExtensions.add(".png");
        //ファイル名のリストを生成
        List<String>filenames = new ArrayList<String>();
        filenames.add("sample.jpg");
        filenames.add("notepad.exe");
        filenames.add("apple.png");
        filenames.add("memo.txt");
        //各ファイルが画像ファイルかどうかを判定
        for(String filename:filenames){
            //ファイル名から拡張子を取得
            String extension = filename.substring(filename.lastIndexOf("."));
            //拡張子が画像ファイルの拡張子に含まれているかどうかを判定
            if(imageExtensions.contains(extension)){
                System.out.println(filename + "は画像ファイルです");
            }else{
                System.out.println(filename + "は画像ファイルではありません");
            }
        }
    }
}