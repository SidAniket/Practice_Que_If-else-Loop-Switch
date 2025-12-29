import java.util.Scanner;
class SeniorCitizen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        char gender = sc.next().charAt(0);

        if (age > 60 && gender == 'F')
            System.out.println("Senior Woman Citizen");
        else if (age > 60 && gender == 'M')
            System.out.println("Senior Man Citizen");
        else
            System.out.println("Not a Senior Citizen");
    }
}
