import java.util.Scanner;
class ProfitLoss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cp = sc.nextInt();
        int sp = sc.nextInt();

        if (sp > cp)
            System.out.println("Profit = " + (sp - cp));
        else if (cp > sp)
            System.out.println("Loss = " + (cp - sp));
        else
            System.out.println("No Profit No Loss");
    }
}
