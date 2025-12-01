class TestOverLoad{
    public static void main(String[] args) {
        
        test();
        test(1);
        test("1");
    }
    static void test(){
        System.out.println("引数なし");
    }
    static void test(int i){
        System.out.println("intの"+i);
    }
    static void test(String i){
        System.out.println("Stringの"+i);
    }
}
