import java.util.*;

public class P11_TypeConversion {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int a = 25;
    long b = a;
    System.out.println("Long Value: " + b);

    System.out.print("Enter an integer number: ");
    float number = sc.nextInt();
    System.out.println("Converted to float: " + number);

    sc.close();
  }
}
