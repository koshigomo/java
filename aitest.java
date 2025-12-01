class Animal{
    public void move(){
        System.out.println("動きます");
    }
}
class Dog extends Animal{
    public void move(){
        System.out.println("犬が走ります");
    }
    public void brak(){
        System.out.println("犬が吠えます");
    }
}
class Main{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.move();
        d.brak();
    }
}
