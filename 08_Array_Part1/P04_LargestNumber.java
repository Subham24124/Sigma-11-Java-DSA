public class P04_LargestNumber {
  public static int getLargest(int numbers[]) {
    int largest = Integer.MIN_VALUE;
    for (int i = 0; i < numbers.length; i++) {
      if (largest < numbers[i]) {
        largest = numbers[i];
      }
    }
    return largest;
  }
  public static void main (String[] args) {
    int numbers[] = {2, 5, 6, 7, 18, 12, 9, 16};
    int ans = getLargest(numbers);
    System.out.println("Largest Value ie: " + ans);
  }
}
