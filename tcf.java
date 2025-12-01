class Test{
    public static void main(String[] args) {
        String s=new String("4");
        try{
            int x=Integer.parseInt(s);
            int y=x/0;
        }catch(NumberFormatException e){
            e.printStackTrace();
        }catch(ArithmeticException e){
            e.printStackTrace();
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            System.out.println("終了");
        }
    }
}