import java.util.Scanner;

class StarPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        switch (n) {
            case 1: System.out.println("Square"); break;
            case 2: System.out.println("Triangle"); break;
            case 3: System.out.println("Pyramid"); break;
            case 4: System.out.println("Diamond"); break;
            case 5: System.out.println("Reverse Triangle"); break;
            default: System.out.println("Invalid choice");
        }
    }
}
