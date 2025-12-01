public class BreakTest {
    static public void main(String[] args){
        outloop:
        for(int i = 0; i<3;i++){
            for(int j = 0;j<3;j++){
                System.out.println("i="+i+"j="+j);
                if(j==2){
                    break outloop;
                }
            }
            System.out.println("Jのループ終了");
        }
        System.out.println("iのループ終了");
    }
}
