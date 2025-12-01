class iftest {
    public static void main(String[] args) {
        String sex = "男";
        int age =25;

        if(sex.equals("男")){
            if(age >= 40){
                System.out.println("若い男です");
            }else{
                System.out.println("年をとった男です");
            }
        }else{
            if(age >=40){
                System.out.println("若い娘です");
            }else{
                System.out.println("お年を召された女性です");
            }
        }
    }
}
