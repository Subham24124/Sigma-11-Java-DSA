public class P02_CallByValue {
  public static void changeNumber(int x) {
    x = 100; 
    System.out.println("Function k andar x = " + x);
  }
  public static void main(String[] args) {
    int a = 10;
    System.out.println("Function call se pahle a = " + a);

    changeNumber(a);
    System.out.println("Function call ke badd a = " + a);

  }
}
