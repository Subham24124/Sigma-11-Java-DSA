import java.util.*;

public class P15_AreaOfSquare {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter side of square: ");
    float side = sc.nextFloat();
    float area = side * side;
    System.out.println("Area of Square is: " + area);
    
    sc.close();
  }
}
