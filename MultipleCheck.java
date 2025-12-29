import java.util.Scanner;
class MultipleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n % 5 == 0 && n % 11 == 0)
            System.out.println("Multiple of 5 and 11");
        else
            System.out.println("Not a multiple of 5 and 11");
    }
}
