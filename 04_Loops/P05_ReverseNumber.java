import java.util.*;

public class P05_ReverseNumber {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number to reverse: ");
    int num = sc.nextInt();

    int rev = 0;

    while (num > 0) {
      int lastDigit = num % 10;
      rev = (rev * 10) + lastDigit;
      num = num / 10;
    }
    System.out.println("Reversed number is: " + rev);

    sc.close();
  }
}
