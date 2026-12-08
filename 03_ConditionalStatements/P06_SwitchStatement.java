import java.util.*;

public class P06_SwitchStatement {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Press a button (1, 2, or 3): ");
    int button = sc.nextInt();

    switch (button) {
      case 1:
        System.out.println("Samosa");
        break;
        case 2:
        System.out.println("Burger");
        break;
        case 3:
        System.out.println("Mango Shake");
        break;
        default:
        System.out.println("We wake up!");
    }

    sc.close();
  }
}
