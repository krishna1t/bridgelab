import java.util.Scanner;
public class A2_q8 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double km = input.nextDouble();

        // 1 mile = 1.6 km ⇒ miles = km / 1.6
        double miles = km / 1.6;

        System.out.println("The total miles is " + miles + " for the given " + km + " km");
        input.close();

    }
}
