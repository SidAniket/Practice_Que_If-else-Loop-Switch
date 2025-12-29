import java.util.Scanner;
class SalaryTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double salary = sc.nextDouble();

        if (salary < 50000)
            System.out.println("No Tax");
        else if (salary <= 100000)
            System.out.println("Tax = " + salary * 0.10);
        else
            System.out.println("Tax = " + salary * 0.20);
    }
}
