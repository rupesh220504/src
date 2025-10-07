package methodGreatest;

import java.util.Scanner;

public class Greatest {
    public int greatest(int a,int b,int c)
    {
        int grt;
        if(a>b && a>c)
        {
            grt=a;
            return a;
        }
        else if(b>a && b>c)
        {
            grt=b;
            return b;
        }
        else if(c>a && c>b)
        {
            grt=c;
            return c;
        }
        return 0;
    }
    public static void main(String[] args) {
        int a,b,c,grt;

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter Three Numbers");
        a = scan.nextInt();
        b = scan.nextInt();
        c = scan.nextInt();

        Greatest gre = new Greatest();
        grt = gre.greatest(a,b,c);

        if(grt==a)
        {
            System.out.println("A is Greatest");
        }
        if(grt==b)
        {
            System.out.println("B is Greatest");
        }
        if(grt==c)
        {
            System.out.println("C is Greatest");
        }
    }
}
