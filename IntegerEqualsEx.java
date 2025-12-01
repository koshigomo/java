class IntegerEqualsExample {
    public static void main(String[] args) {
        Integer a = 1000;
        Integer b = 1000;
        System.out.println(a == b);       // false
        System.out.println(a.equals(b));  // true
    }
}