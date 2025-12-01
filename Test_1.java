class Test{
    public static void main(String[] args) {
        int a = 100;
        int b = 5;
        try{
            int c = a/b;
            System.out.println(c);
        }catch(ArithmeticException e){
            System.out.println("数値演算でエラー");
        }finally{
            System.out.println("おしまい");
        }   
        
    }
}