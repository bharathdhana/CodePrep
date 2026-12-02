import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    static void main(String[] args) {
        int[][] intervals =  {{1,3},{2,6},{8,10},{15,18}};
        int[][] res = merge(intervals);

        for(int[] num : res) {
            System.out.println(Arrays.toString(num));
        }
    }

    static int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        List<int[]> res = new ArrayList<>();
        res.add(intervals[0]);

        for(int i=1; i<intervals.length; i++) {
            int[] last = res.get(res.size() - 1);

            if(intervals[i][0] <= last[1]) {
                last[1] = Math.max(last[1], intervals[i][1]);
            } else {
                res.add(intervals[i]);
            }
        }
        return res.toArray(new int[res.size()][]);
    }
}
