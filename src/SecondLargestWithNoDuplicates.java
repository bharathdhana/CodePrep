import java.util.HashSet;
import java.util.Set;

public class SecondLargestWithNoDuplicates {
    static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 20, 15};

        Set<Integer> set = new HashSet<>();
        for(int num : arr) {
            set.add(num);
        }

        int largest = Integer.MIN_VALUE;
        int secondLarg = Integer.MIN_VALUE;
        for(int num : set) {
            if(num > largest) {
                secondLarg = largest;
                largest = num;
            } else if(num > secondLarg && num != largest) {
                secondLarg = num;
            }
        }
        System.out.println(secondLarg);
    }
}
