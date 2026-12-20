class MerchantFee{
    public static void main(String[] args){
        long payment = 125_050L;
        long platformFee = 2_525L;
        long netPayoutPaise = Math.subtractExact(payment, platformFee);
        long ruppes = netPayoutPaise/100;
        long paise = netPayoutPaise%100;
        System.out.println("Net payout (paise): " + netPayoutPaise);
        System.out.println("Rupees: "+ ruppes + " Paise: "+ paise);
    }
}