package Binary_Search;

public class BinarySearch {

    public static void main(String[] args) {
        int[] arr = {-12,-4,0,4,17,24,33,53,69,96};
        int target = 24;
        int ans = binarysearch(arr,target);
        System.out.println(ans);
    }
    static int binarysearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        while (start <= end){
            int mid = start + (end - start) / 2;

            if(target < arr[mid]){
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
}

