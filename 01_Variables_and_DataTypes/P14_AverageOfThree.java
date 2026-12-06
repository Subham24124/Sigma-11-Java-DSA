import java.util.*;

public class P14_AverageOfThree {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter first Number: ");
    float a = sc.nextFloat();

    System.out.print("Enter second Number: ");
    float b = sc.nextFloat();

    System.out.print("Enter third Number: ");
    float c = sc.nextFloat();

    float avg = (a + b + c) / 3;
    System.out.println("Average of these three number is: " + avg); 

    sc.close();
  }
}
