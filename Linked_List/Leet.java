package Linked_List;

public class Leet {
    static int  mysqrt(int x){

        if(x==0 || x==1){
            return x;
        }
        int start=1,end=x,result=0;
        while (start<= end){
            int mid = start + (end - start)/2;

            if(mid == x/mid){
                return mid;
            }
            else if (mid< x/mid) {
                start = mid+1;
                result =mid;
            }
            else {
                mid = mid-1;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Leet l = new Leet();
        int x1 = 8;
        System.out.println(l.mysqrt(x1));
    }
}

