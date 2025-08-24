import java.util.Scanner;
public class A2_q12 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter base of the triangle (cm): ");
        double base = input.nextDouble();

        System.out.print("Enter height of the triangle (cm): ");
        double height = input.nextDouble();

        double areaCm2 = 0.5 * base * height;

        // 1 cm² = 0.1550 in²
        double areaInch2 = areaCm2 * 0.1550;

        System.out.println("The area of the triangle is " + areaCm2 + " square centimeters "
                + " and " + areaInch2 + " square inches.");
                input.close();

    }
}

