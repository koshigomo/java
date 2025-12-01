public class fortest2 {
    public static void main(String[] args) {//メインメソッド
        //for文、前処理はint型の変数iを宣言して0を代入,条件はi<5
        //後処理はiをインクリメント
        for(int i = 0;i<5;i++){
            //外側forと同じ、int型の変数jを宣言して0を代入,条件はj<5
            //後処理はjをインクリメント
            for(int j =0;j<5;j++){
            System.out.print(" "+i+j);
        }
        System.out.println();
    }
    }
}
