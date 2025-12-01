class Test{
    public static void main(String[] args) {
        Store s = new Store(20);
        try{
            s.sell(30);
        }catch(ShortStockException e){
            e.printStackTrace();
        }
    }
}
class Store{
    private int _stock=0;
    public Store(int stock){
        _stock = stock;
    }
    public void sell(int order) throws ShortStockException{

        if(order>_stock){
            throw new ShortStockException("在庫不足");
        }else{
            _stock-=order;
        }
    }
}
class ShortStockException extends Exception{
    ShortStockException(String mess){
        super(mess);
    }
}