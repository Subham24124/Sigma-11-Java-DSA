public class P10_ScopeDemo {
  public static void printSum() {
    int s = 45;
    System.out.println("Inside printSum: s = " + s);
  }
  public static void main(String[] args) {
    printSum();
    int p = 10;

    {
      int blockVar = 99;
      System.out.println("Inside block: p = " + p + ", blockVar = " + blockVar);
    }
    System.out.println("Outside block: p = " + p);
  }
}
