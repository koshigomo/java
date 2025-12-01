public class WrapperClassEx2 {
    public static void main(String[] args) {
        Double x =Double.valueOf(10.25);
        //doubleに戻す
        double d = x.doubleValue();
        System.out.println(d);

        int i =x.intValue();
        System.out.println(i);
    }
    
}
