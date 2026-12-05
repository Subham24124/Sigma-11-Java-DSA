import java.util.*;

public class P07_InputInJava {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    //1. For single word input
    System.out.print("Enter a word : ");
    String input = sc.next();
    System.out.println("Output: " + input);

    //2. For full line input
    sc.nextLine();
    System.out.print("Enter full name : ");
    String name = sc.nextLine();
    System.out.println("Output " + name);

    //3. For integer input
    System.out.print("Enter a number : ");
    int number = sc.nextInt();
    System.out.println("Output " + number);

    //4. For decimal input
    System.out.print("Enter a decimal number : ");
    float price = sc.nextFloat();
    System.out.println("Output " + price);

    //5. For true/false input
    System.out.print("Enter true or false : ");
    boolean isJavaFun = sc.nextBoolean();
    System.out.println("Output " + isJavaFun);

    sc.close();
  }
}
