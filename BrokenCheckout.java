class BrokenCheckout {
    public static void main(String[] args) {
        long walletPaise = 3_000_000_000L;
        long basePaise = 60_000L;
        long gstPaise = 1_800L;
        boolean isVip = false;

        System.out.println("Total bill (paise): " + (basePaise + gstPaise));

        if (isVip && basePaise >= 50_000L) {
            System.out.println("Cashback applied");
        } else {
            System.out.println("No cashback");
        }

        long totalBill = Math.addExact(basePaise, gstPaise);
        long remaining = Math.subtractExact(walletPaise, totalBill);
        System.out.println("Remaining wallet (paise): " + remaining);
    }
}