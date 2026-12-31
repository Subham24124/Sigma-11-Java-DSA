public class P03_KadanesAlgorithm {
  public static void kadanes(int numbers[]) {
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;

    for (int i = 0; i < numbers.length; i++) {
      currSum = currSum + numbers[i];
      maxSum = Math.max(currSum, maxSum);
      if (currSum < 0) {
        currSum = 0;
      }
    }
    System.out.println("Our max subarray sum is: " + maxSum);
  }

  public static void main(String[] args) {
    int numbers[] = {-2,-3,4,-1,-2,1,5,-3};
    kadanes(numbers);

    int negNumbers[] = {-4,-2,-7,-1,};
    kadanes(negNumbers);
  }
}
