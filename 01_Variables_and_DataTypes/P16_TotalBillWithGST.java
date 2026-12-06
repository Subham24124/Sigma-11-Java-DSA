import java.util.*;

public class P16_TotalBillWithGST {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter Price of Pen: ");
    float pen = sc.nextFloat();

    System.out.print("Enter Price of Pencil: ");
    float pencil = sc.nextFloat();

    System.out.print("Enter Price of Eraser: ");
    float eraser = sc.nextFloat();

    float amount = (pen + pencil + eraser)* 1.18f;
    System.out.println("Total Payable amount including 18% GST is: " + amount);

    sc.close();
  }
}
