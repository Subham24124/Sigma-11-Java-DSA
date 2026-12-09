import java.util.*;

public class P07_BreakExample {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    do {
      System.out.print("Enter your number: ");
      int n = sc.nextInt();

      if (n % 10 == 0) {
        System.out.println("10 ka multiple mil gaya, loop khatam!");
        break;
      }

      System.out.println("Aapne daala: " + n);
    } while (true);

    sc.close();
  }
}
