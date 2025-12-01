public class p8501 {
    public static void main(String[] args) {
        int i =0;
        int j =0;
        while (i<5) {
            while(j<5){
                if(i+j==4){
                    System.out.print("☆");
                }else{
                    System.out.print(" ");
                }
                j++;
            }
            System.out.println();
            j = 0;
            i++;
        }
    }
}
