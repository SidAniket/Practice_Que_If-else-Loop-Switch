import java.util.Scanner;

class Season {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int s = sc.nextInt();

        switch (s) {
            case 1: System.out.println("Summer"); break;
            case 2: System.out.println("Rainy"); break;
            case 3: System.out.println("Winter"); break;
            case 4: System.out.println("Spring"); break;
            default: System.out.println("Invalid choice");
        }
    }
}
