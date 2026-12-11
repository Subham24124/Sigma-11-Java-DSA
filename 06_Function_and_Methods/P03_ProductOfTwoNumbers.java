import java.util.Scanner;

public class P03_ProductOfTwoNumbers {
  public static int multiply(int a, int b) {
    int product = a * b;
    return product;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter first number: ");
    int a = sc.nextInt();

    System.out.print("Enter second number: ");
    int b = sc.nextInt();

    int prod = multiply(a, b);
    System.out.println("Product of " + a + " and " + b + " = " + prod );

    int prod2 = multiply(20, 30);
    System.out.println("Product of 20 and 30 is " + prod2);

    sc.close();
  }
}
