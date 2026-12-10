import java.util.*;

public class P12_Factorial {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter number: ");
    int num = sc.nextInt();
    long fact = 1;
    for (int i = 1; i <= num; i++) {
      fact = fact * i;
    }
    System.out.println("Factorial of your enterd number is: " + fact);

    sc.close();
  }
}
