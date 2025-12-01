class Product implements Printable {
    private String _name;
    private int _price;

    public Product(String n, int p) {
        _name = n;
        _price = p;
    }

    public void print() {
        Class c = getClass();
        String name = c.getName();
        System.out.println("Class Name: " + name);
        System.out.println("Name: " + _name);
        System.out.println("Price: " + _price);
    }
}
