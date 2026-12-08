import java.util.*;

public class P07_Calculator {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter First number (a): ");
    int a = sc.nextInt();

    System.out.print("Enter Operator (+,-,*,/,%): ");
    char operator = sc.next().charAt(0);

    System.out.print("Enter Second number (b): ");
    int b = sc.nextInt();

    switch (operator) {
      case '+':
      System.out.println("Result: " + (a+b));
      break;
      case '-':
      System.out.println("Result: " + (a-b));
      break;
      case '*':
      System.out.println("Result: " + (a*b));
      break;
      case '/':
        if (b != 0) {
      System.out.println("Result: " + (a/b));
        } else {
          System.out.println("Cannot divide by zero!");
        }
        break;
      case '%':
      System.out.println("Remainder: " + (a%b));
      break;
      default:
      System.out.println("Wrong Operator!");
    }

    sc.close();
  }
}
