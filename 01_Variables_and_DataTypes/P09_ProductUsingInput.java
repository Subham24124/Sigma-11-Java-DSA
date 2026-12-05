import java.util.*;

public class P09_ProductUsingInput {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter first number : ");
    int a = sc.nextInt();

    System.out.print("Enter Second number : ");
    int b = sc.nextInt();

    int product = a*b;
    System.out.println("Product is : " + product);

    sc.close();
  }
}
