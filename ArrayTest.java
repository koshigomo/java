public class ArrayTest {
    public static void main (String[]args){

        //配列変数の宣言
        String[] sArray;

        //宣言した配列変数に生成した配列を代入
        sArray = new String[3];

        sArray[0]= "あずま";
        sArray[1]="いじゅういん";
        sArray[2]="いちかわ";

        System.out.println(sArray[0]);
        System.out.println(sArray[1]);
        System.out.println(sArray[2]);
    }
}
