class BatchTotal{
    public static void main(String[] args){
        long totalPaise = 0L;
        for ( int payment = 0 ; payment < 5; payment++){
            System.out.println("Total Paise:" + totalPaise);
            totalPaise = Math.addExact(totalPaise, 25_050L);
        }
        long rupees = totalPaise/100;
        long paise = totalPaise%100;
        System.out.println("Rupees: " + rupees + " Paise: " + paise);
    }
}