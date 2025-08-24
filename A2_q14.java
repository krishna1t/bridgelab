import java.util.Scanner;
public class A2_q14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceFeet = input.nextDouble();

        // 1 yard = 3 feet
        double yards = distanceFeet / 3;

        // 1 mile = 1760 yards
        double miles = yards / 1760;

        System.out.println("The distance is " + yards + " yards and " + miles + " miles.");
        input.close();

    }
}
