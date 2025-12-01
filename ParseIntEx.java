class ParseIntEx{
    public static void main(String[] args) {
        String s = "100";

        int decimal = Integer.parseInt(s);
        System.out.println(decimal);

        int binary = Integer.parseInt(s,2);
        System.out.println(binary);

        int hex = Integer.parseInt(s,16);
        System.out.println(hex);
    }
}