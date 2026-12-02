import java.util.ArrayList;
import java.util.List;

public class SubSetOfArray {
    static void main(String[] args) {
        int[] arr = {1,2,3};
        List<List<Integer>> res = subset(arr);

        System.out.println("subsets: ");
        for(List<Integer> sub : res) {
            System.out.print(sub + ", ");
        }
    }

    static List<List<Integer>> subset(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());

        for(int num : nums) {
            int size = res.size();

            for(int i=0; i<size; i++) {
                List<Integer> newSubSet = new ArrayList<>(res.get(i));
                newSubSet.add(num);
                res.add(newSubSet);
            }
        }
        return res;
    }
}

