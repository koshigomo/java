class Sales implements Printable {
    private int _sale;
    private int _count;

    public void addSale(int s) {
        _sale += s;
    }

    public void addCount(int c) {
        _count += c;
    }

    public void print() {
        Class c = getClass();
        String name = c.getName();
        System.out.println("Class Name: " + name);
        System.out.println("Sale: " + _sale);
        System.out.println("Count: " + _count);
    }
}
