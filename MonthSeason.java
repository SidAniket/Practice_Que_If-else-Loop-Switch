import java.util.Scanner;
class MonthSeason {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();

        if (m >= 3 && m <= 6)
            System.out.println("Summer");
        else if (m >= 7 && m <= 9)
            System.out.println("Rainy");
        else
            System.out.println("Winter");
    }
}
