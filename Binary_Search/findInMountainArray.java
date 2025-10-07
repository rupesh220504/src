package Binary_Search;

public class findInMountainArray {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,1};
        int target = 3;

        findInMountainArray obj = new findInMountainArray();
        int ans = obj.search(arr,target);

        System.out.println(ans);

    }
    int search(int[] arr,int target){
        int peak = peakIndexInMountaininArray(arr);
        int firstTry = orderAgnosticsBS(arr, target,0,peak);
        if(firstTry != -1){
            return firstTry;
        }
        return orderAgnosticsBS(arr,target,peak+1,arr.length-1);
    }
    public int peakIndexInMountaininArray(int[] arr){

        int start = 0;
        int end = arr.length -1;

        while(start < end){
            int mid = start + (end - start) /2;
            if(arr[mid] > arr[mid + 1]){
                end = mid;
            }else{
                start = mid +1;
            }
        }
        return start;
    }
    static int orderAgnosticsBS(int[] arr, int target,int start,int end){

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
