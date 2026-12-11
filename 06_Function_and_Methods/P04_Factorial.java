import java.util.Scanner;

public class P04_Factorial {
  public static int factorial(int n) {
    int f = 1;
    for (int i =1; i <= n; i++) {
      f = f * i;
    }
    return f;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number to find factorial: ");
    int num = sc.nextInt();

    int result = factorial(num);
    System.out.println("Factorial of " + num + " is " + result);

    sc.close();
  }
}
