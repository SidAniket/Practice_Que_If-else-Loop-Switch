import java.util.Scanner;

class TollTax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String vehicle = sc.next();

        switch (vehicle.toLowerCase()) {
            case "car": System.out.println("Toll = 50"); break;
            case "bike": System.out.println("Toll = 20"); break;
            case "bus": System.out.println("Toll = 100"); break;
            case "truck": System.out.println("Toll = 150"); break;
            default: System.out.println("Invalid vehicle");
        }
    }
}
