class StatusCheck{
    public static void main(String[] args){
        String expected = "CAPTURED";
        String fromBank = new String("CAPTURED");
        System.out.println("using == " + (expected == fromBank));
        System.out.println("equals "+ (expected.equals(fromBank)));
    }
}