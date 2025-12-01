interface Printable {
    void printInfo();
}

class Student implements Printable {
    private String _name;
    private String _address;

    public Student(String n, String a) {
        _name = n;
        _address = a;
    }

    @Override
    public void printInfo() {
        Class c = getClass();
        String name = c.getName();
        System.out.println(name + " _name=" + _name + " _address=" + _address);
    }
}

class Product implements Printable {
    private String _name;
    private int _price;

    public Product(String n, int p) {
        _name = n;
        _price = p;
    }

    @Override
    public void printInfo() {
        Class c = getClass();
        String name = c.getName();
        System.out.println(name + " _name=" + _name + " _price=" + _price);
    }
}

class Sales implements Printable {
    private int _sale;
    private int _count;

    public void addSale(int s) {
        _sale += s;
    }

    public void addCount(int c) {
        _count += c;
    }

    @Override
    public void printInfo() {
        Class c = getClass();
        String name = c.getName();
        System.out.println(name + " _sale=" + _sale + " _count=" + _count);
    }
}

class Test {
    public static void main(String[] args) {
        Printable p1 = new Student("田中", "Tokyo");
        Printable p2 = new Product("Keyboard", 2500);
        Sales s = new Sales();
        s.addSale(5000);
        s.addCount(3);
        Printable p3 = s;

        p1.printInfo();
        p2.printInfo();
        p3.printInfo();
    }
}
