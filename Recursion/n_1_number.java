package Recursion;

public class n_1_number {
    public static void main(String[] args) {
        concept(5);
    }
    static void concept (int n){
        if(n == 0){                           //concept of --n & n--
            return;
        }
        System.out.println(n);
        concept(--n);
    }
    static void fun (int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        fun(n-1);
    }
    static void funrev (int n){
        if(n == 0){
            return;
        }
        funrev(n-1);
        System.out.println(n);
    }
    static void funboth (int n){
        if(n == 0){
            return;
        }
        System.out.println(n);
        funboth(n-1);
        System.out.println(n);
    }

}
