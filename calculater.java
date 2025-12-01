class calculater {
    public static void main(String[] args) {
        int [][] icalc = {
            {63,90,75,45,81},
            {85,100,95,80,90},
            {100,100,100,100,100}
        };

        for (int i = 0;i < icalc.length;i++){
            int sum = 0;
            for (int j = 0;j < icalc[i].length;j++){
                System.out.print("\t"+icalc[i][j]);
                sum +=icalc[i][j];
            }
            System.out.println("\t|"+sum/icalc[i].length);
        }
    }
}
