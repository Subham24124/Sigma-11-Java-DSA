import java.util.Scanner;

public class P01_ArrayBasics {
  public static void main(String[] args) {
    int marks[] = new int[50];
    Scanner sc = new Scanner(System.in);

    //Input
    System.out.print("Physics ka marks dalo: ");
    marks[0] = sc.nextInt();
    System.out.print("Chemistry ka marks dalo: ");
    marks[1] = sc.nextInt();
    System.out.print("Maths ka marks dalo: ");
    marks[2] = sc.nextInt();

    //Output
    System.out.println("Phy : " + marks[0]);
    System.out.println("Chem : " + marks[0]);
    System.out.println("Math : " + marks[0]);

    //Percentage
    int percentage = (marks[0] + marks[1] + marks[2]) / 3;
    System.out.println("Percentage = " + percentage + "%");

    //Update
    marks[2] = marks[2] + 1;
    System.out.println("Updated Math: " + marks[2]);

    //Length
    System.out.println("Array ki total length= " + marks.length);

    sc.close();
  }
  
}
