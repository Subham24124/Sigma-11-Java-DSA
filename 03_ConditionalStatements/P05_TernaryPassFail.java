import java.util.*;

public class P05_TernaryPassFail {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Student marks: ");
    int marks = sc.nextInt();

    String status = (marks >= 33) ? "PASS" : "FAIL";
    System.out.println("Result: " + status);

    sc.close();
  }
}
