public class P04_LogicalOperators {
  public static void main(String[] args) {
    
    //1. Logical AND (&&)
    System.out.println((3>2) && (5>0));
    System.out.println((3>2) && (5<0));

    //2. Logical OR (||)
    System.out.println((3>2) || (5>0));
    System.out.println((3<2) || (5<0));

    //3. Logical NOT (!)
    System.out.println(!(3>2));
    System.out.println(!(0>5));
  }
}
