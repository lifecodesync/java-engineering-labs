import java.util.Scanner;
class RiskBank{
    static String classifyRisk(int score){
        if (score < 0 || score > 100){
            throw new IllegalArgumentException("Score cant be Negative or above 100");
        }
        if (score <= 30 ){
            return("Low Risk");
        }
        else if (score > 30 && score <= 70 ){
            return("Review Required");
        }
        else {
            return("High Risk Reject");
        }
        
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter score: ");
        int score = sc.nextInt();
        String Band = classifyRisk(score);
        System.out.println(Band);
        sc.close();
    }
}