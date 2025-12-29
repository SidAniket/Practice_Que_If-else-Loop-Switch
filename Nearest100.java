import java.util.Scanner;
class Nearest100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (Math.abs(100 - a) < Math.abs(100 - b))
            System.out.println(a + " is nearer");
        else
            System.out.println(b + " is nearer");
    }
}
