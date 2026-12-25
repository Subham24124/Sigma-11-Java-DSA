public class P05_SmallestNumber {
  public static int getSmallest(int numbers[]) {
    int smallest = Integer.MAX_VALUE;
    for (int i = 0; i < numbers.length; i++) {
      if (smallest > numbers[i]) {
        smallest = numbers[i];
      }
    }
    return smallest;
  }
  public static void main (String[] args) {
    int numbers[] = {25, 36, 64, 23, 18, 29, 34};
    int ans = getSmallest(numbers);
    System.out.println("Smallest Number is: " + ans);
  }
}
