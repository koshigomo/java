class X{
    public void show(){}
}

class A extends X{
    public void show(){
        System.out.println("A");
    }
}

class B extends X{
    public void show(){
        System.out.println("B");
    }
}

class Test{
    public static void main(String[] args) {
        X a = new A();
        X b = new B():
        a.show();
        b.show();
    }
}