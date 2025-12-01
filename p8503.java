public class p8503 {
    public static void main(String[] args) {
        int i=0;
        int j=0;
        while(i<5){
            if(i==0||j==0){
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