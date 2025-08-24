import java.util.Scanner;
public class A3_q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input values
        System.out.println("Enter three integers (a, b, c): ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Perform operations
        int result1 = a + b * c;     // Multiplication has higher precedence than addition
        int result2 = a * b + c;     // Multiplication first, then addition
        int result3 = c + a / b;     // Division before addition
        int result4 = a % b + c;     // Modulus before addition

        // Output
        System.out.println("The results of Int Operations are: " 
                + result1 + ", " + result2 + ", " + result3 + ", " + result4);

        sc.close();
    }
}
