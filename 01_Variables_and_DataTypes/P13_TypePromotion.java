public class P13_TypePromotion {
  public static void main(String[] args) {

    //Rule:1 byte, short, char automatically promote to int in expressions
    char a = 'a';
    char b = 'b';
    System.out.println((int)(b));
    System.out.println((int)(a));
    System.out.println(b - a);

    //Rule:2 Whole expression promotes to the largest data type (long, float, double)
    int num1 = 10;
    float num2 = 20.25f;
    long num3 = 25;
    double num4 = 30;
    double ans = num1 + num2 + num3 + num4;
    System.out.println(ans);
  }
}
