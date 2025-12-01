class TestOverLoad{
    public static void main(String[] args) {
        int x;
        System.out.println(test());
        x=test(10,20);
        System.out.println(x+"int型です");
        x=test("10","20");
        System.out.println(x+"IntegerクラスのparseIntメソッドで処理してから返します");
    }
    static String test(){
        return "計算不能";
    }
    static int test(int a,int b){
        return a+b;
    }
    static int test(String a,String b){
        int c=Integer.parseInt(a);
        int d=Integer.parseInt(b);
        return c+d;
    }
}