package Binary_Search;

public class Mountain_Array_peak {
    public static void main(String[] args) {

        int[] arr ={2,3,4,5,3,1};
        Mountain_Array_peak obj = new Mountain_Array_peak();
        int ans = obj.peakIndexInMountaininArray(arr);

        System.out.println(ans);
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
}