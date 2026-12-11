public class P06_FunctionOverloading {
  public static int sum(int a, int b) {
    return a + b;
  }
  public static int sum(int a, int b, int c) {
    return a + b + c;
  }
  public static float sum(float a, float b) {
    return a + b;
  } 
  public static void main(String[] args) {
    System.out.println("Sum of 2 ints (5 + 3) = " + sum(5,3));
     System.out.println("Sum of 3 ints (5 + 2 + 1) = " + sum(5, 2,1));
      System.out.println("Sum of 2 floats (3.2f + 4.8f) = " + sum(3.2f, 4.8f));
  }
}
