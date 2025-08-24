import java.util.Scanner;
public class A3_q3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the perimeter of a square: ");
        double perimeter = sc.nextDouble();

        double side = perimeter / 4;

        System.out.println("The side of the square is " + side);

        sc.close();
    }
}

