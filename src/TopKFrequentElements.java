import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {
    static void main(String[] args) {
        int[] arr = {1, 1, 1, 2, 2, 3};
        int k = 2;

        int[] res = topKFrequent(arr, k);

        for(int num : res) {
            System.out.print(num + " ");
        }
    }

    static int[] topKFrequent(int[] arr, int k) {
         Map<Integer, Integer> freq = new HashMap<>();
         for(int num : arr) {
             freq.put(num, freq.getOrDefault(num, 0) + 1);
         }

         List<Integer> unique = new ArrayList<>(freq.keySet());
         unique.sort((a,b) -> freq.get(b) - freq.get(a));

         int[] res = new int[k];
         for(int i=0; i<k; i++) {
             res[i] = unique.get(i);
         }
         return res;
    }
}
