import java.util.Scanner;
public class A3_q2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter base and height of triangle in cm: ");
        double base = sc.nextDouble();
        double height = sc.nextDouble();

        double areaCm = 0.5 * base * height;
        double areaInches = areaCm / (2.54 * 2.54); // convert cm² to in²

        System.out.println("The Area of the triangle in sq in is " + areaInches + " and sq cm is " + areaCm);

        sc.close();
    }
}

