class Test{
    public static void main(String[] args) {
        //Storeのインスタンス化
        Store s=new Store(50);
        //orderを何回か行って例外を引き起こして、最後に在庫を出力
        try{
            s.order(20);
            s.order(20);
            s.order(20);
        }catch(NoStockException e){
            s.showStock();
            e.printStackTrace();
        }
    }
}
class Store{
    int _stock;//在庫
    Store(int stock){
        _stock=stock;
        System.out.println("在庫数="+_stock);
    }
    //注文処理
    void order(int kosu)throws NoStockException{
        if(kosu <=_stock){
            _stock -= kosu;
            System.out.println(kosu+"個注文");
        }else{
            throw new NoStockException("在庫不足");
        }
        System.out.println("残り在庫="+_stock);
    }
    void showStock(){
        //在庫の出力
        System.out.println("現在の在庫:"+_stock);
    }
}
//メッセージ付きの独自例外クラス
class NoStockException extends Exception{
    public NoStockException(String msg){
        super(msg);
    }
}