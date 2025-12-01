class Myclass{
    public int x = 10;
    public int getX(){
        return x;
    }
}

class MySubClass extends Myclass{
    public int x = 20;
    public int getX(){
        return x;
    }
}

class Test{
    public static void main(String[] args) {
        Myclass a = new MySubClass();
        System.out.println(a.x);
        System.out.println(a.getX());
    }
}