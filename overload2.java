class TestOverLoad{
    public static void main(String[] args) {
        
        test();
        test("将司","建夫");
        test("カツオ","ワカメ","タラオ");
    }
    static void test(){
        System.out.println("そして誰もいなくなった");
    }
    static void test(String s,String i){
        System.out.println(s+"と"+i+"は二人兄弟です");
    }
    static void test(String s,String i,String n){
        System.out.println(s+"と"+i+"と"+n+"は三人兄弟です");
    }
}