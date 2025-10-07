package LinearSearch;

public class Minimum {
    public static void main(String[] args) {
        int[] arr = {43,56,2,7,3,97,54};
        System.out.println("Minimun Number is: "+min(arr));
    }

    static int min(int[] arr){
        int ans = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] < ans){
                ans = arr[i];
            }
        }
        return ans;
    }
}
