public class P01_FunctionDemo {
  public static int addNumbers(int num1, int num2) {
    int sum = num1 + num2;
    return sum;
  }
    public static void main(String[] args) {
      int a = 10; 
      int b = 20;
      int result = addNumbers(a, b);
      System.out.println("Total Sum = " + result);
    }
}
