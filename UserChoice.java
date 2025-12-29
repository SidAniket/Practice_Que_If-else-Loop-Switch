import java.util.Scanner;

class UserChoice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        switch (choice) {
            case 1: System.out.println("Start"); break;
            case 2: System.out.println("Stop"); break;
            case 3: System.out.println("Restart"); break;
            default: System.out.println("Invalid choice");
        }
    }
}
