import java.util.Scanner;
class TimeGreeting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int time = sc.nextInt();

        if (time <= 11)
            System.out.println("Good Morning");
        else if (time <= 16)
            System.out.println("Good Afternoon");
        else if (time <= 20)
            System.out.println("Good Evening");
        else
            System.out.println("Good Night");
    }
}
