class PrintableClient {
    public static void main(String[] args) {
        Student s = new Student("Taro", "Tokyo");
        Product p = new Product("Pen", 100);
        Sales sa = new Sales();
        sa.addSale(1000);
        sa.addCount(5);

        s.print();
        System.out.println("---");
        p.print();
        System.out.println("---");
        sa.print();
    }
}
