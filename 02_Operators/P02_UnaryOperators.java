public class P02_UnaryOperators {
  public static void main(String[] args) {
    //1. Pre-Increment (++a);
    int a1 = 10;
    int b1 = ++a1;
    System.out.println(a1);
    System.out.println(b1);

    //2. Post-Increment (a++);
    int a2 = 10;
    int b2 = a2++;
    System.out.println(a2);
    System.out.println(b2);

    //3. Pre-Decrement (--a);
    int a3 = 10;
    int b3 = --a3;
    System.out.println(a3);
    System.out.println(b3);

    //4. Post-decrement (a--);
    int a4 = 10;
    int b4 = a4--;
    System.out.println(a4);
    System.out.println(b4);
  }
}
