package Binary_Search;

public class OrderAgnosticsBS {
    public static void main(String[] args) {
        int[] arr = {90,87,79,63,58,42,5,2,0,-1,-56,-96};
        int target = 0;
        int ans = orderAgnosticsBS(arr,target);
        System.out.println(ans);
    }
    static int orderAgnosticsBS(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;

        boolean isAsc = arr[start] < arr[end];

        while (start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }

            if(isAsc){
                if(target < arr[mid]) {
                    end = mid - 1;
                }else {
                    start = mid + 1;
                }
            }
            else {
                if (target > arr[mid]) {
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }

            }
        }
        return -1;
    }

}
