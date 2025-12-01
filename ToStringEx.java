class ToStringExample {
    public static void main(String[] args) {
        // Integer -> String
        Integer wrappedInt = 123;
        String s = wrappedInt.toString();
        System.out.println(s);

        // int -> String
        int primitiveInt = 123;
        s = Integer.toString(primitiveInt);
        System.out.println(s);
    }
}
