class toIntTest{
    public static void main(String[] args) {
        int number = toInt(args[0]);
        System.out.println(number);
    }
    public static int toInt(String s){
        int i;
        try{
            i=Integer.parseInt(s);
        }catch(NumberFormatException e){
            i = 0;
        }
        return i;
    }
}