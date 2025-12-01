public class p8504 {
    public static void main(String[] args) {
        int i=0;
        int j=0;
        while(i<5){
            while(j<5)
                if(i==0||j==0||i==4||j==4){
                    System.out.print("☆");
                }else{
                    System.out.print(" ");
                }
                j++;
        }
        System.out.println();
        j=0;
        i++;
    }
}
