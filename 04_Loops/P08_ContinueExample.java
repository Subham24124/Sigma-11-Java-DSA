import java.util.*;

public class P08_ContinueExample {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    for (int i = 1; i <= 5; i++) {
      System.out.println("Enter a number: ");
      int n = sc.nextInt();

      if (n % 10 == 0) {
        System.out.println("10 ka multiple skip ho gaya!");
        continue;
      }
      System.out.println("Number was: " + n);
    }
    sc.close();
  }
}
