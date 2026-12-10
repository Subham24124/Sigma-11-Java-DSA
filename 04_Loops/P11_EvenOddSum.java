import java.util.*;

public class P11_EvenOddSum {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int evenSum = 0;
    int oddSum = 0;
    System.out.print("Enter total no of numbers you want to add: ");
    int count = sc.nextInt();
    System.out.println("Ab " + count + " numbers daalein: " );
    for (int i = 1; i <= count; i++) {
      int num = sc.nextInt();
      if (num % 2 == 0) {
        evenSum += num;
      } else {
        oddSum += num;
      }
    }
    System.out.println("Sum of even numbers: " + evenSum);
    System.out.println("Sum of odd numbers: " + oddSum);

    sc.close();
  }
}
