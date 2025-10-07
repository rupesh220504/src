package LinearSearch;


public class LinearSearchString {

    public static void main(String[] args) {

        String name = "Rupesh";
        char target = 's';
        System.out.println(search(name,target));       //System.out.println(Arrays.toString(name.toCharArray()));
    }

    static boolean search(String str,char target) {
        if (str.length() == 0) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {                 //for(char ch : str.toCharArray()){
            if (target == str.charAt(i)) {                       //if (ch == target) {
                return true;                                     //return true;
            }                                                    //}
        }
        return false;
    }
}
