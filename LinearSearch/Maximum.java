package LinearSearch;

public class Maximum {
    public static void main(String[] args) {
        int[] arr={54,24,87,57,91,56,98,87};
        System.out.println("Maximun Number is: "+max(arr));
    }
    static int max(int[] arr){
        int ans = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > ans){
                ans = arr[i];
            }
        }
        return ans;
    }
}
