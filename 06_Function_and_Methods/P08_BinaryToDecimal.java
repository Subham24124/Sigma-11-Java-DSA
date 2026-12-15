import java.util.Scanner;

public class P08_BinaryToDecimal {
  public static void binToDec(int binNum) {
    int myNum = binNum;
    int pow = 0;
    int decNum = 0;

    while (binNum > 0) {
      int lastDigit = binNum % 10;
      if (lastDigit != 0 && lastDigit != 1) {
        System.out.println("Invalid Binary Number! Enter 0s and 1s only.");
        return;
      }
      decNum = decNum + (lastDigit * (int) Math.pow(2, pow));
      pow++;
      binNum = binNum / 10;
    }
    System.out.print("Decimal of" + myNum + " = " + decNum);
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a binary number (0s and 1s only): ");
    int binNum = sc.nextInt();

    binToDec(binNum);

    sc.close();
  }
}
