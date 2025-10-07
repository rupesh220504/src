package LinearSearch;

public class Main {

    public static void main(String[] args) {

        int[] nums = {34,65,87,57,29,96,17};
        int target = 57;
        int ans = linearSearch(nums,target);
        System.out.println(ans);
    }

    static int linearSearch(int[] arr,int target){
        if(arr.length == 0){
            return -1;
        }
        for(int element : arr){
            if(element == target){
                return element;
            }
        }
        return Integer.MAX_VALUE;
    }
}
