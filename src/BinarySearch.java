public class BinarySearch {
    static void main(String[] args) {
        int[] arr = {2, 5, 8, 12, 16, 23, 38};
        int target = 16;
        int res = search(arr, target);
        System.out.println("Element is present in position: "  + res);
    }

    static int search(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left ) / 2;
            if(arr[mid] == target) return mid;
            else if(arr[mid] < target) left = mid + 1;
            else right =  mid - 1;
        }
        return -1;
    }
}
