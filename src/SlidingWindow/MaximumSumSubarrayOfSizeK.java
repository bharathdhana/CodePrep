package SlidingWindow;

import java.util.HashMap;
import java.util.Map;

public class MaximumSumSubarrayOfSizeK {
    static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;

        int windowSum = 0;
        int maxSum = 0;

        for(int i=0; i<k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        for(int i=k; i<arr.length; i++) {
            windowSum += arr[i];
            windowSum -= arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        System.out.println("Maximum sum of contiguous sub array of size k: " + maxSum);
    }
}
