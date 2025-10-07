package StringRecursion;

import java.util.ArrayList;

public class SubSequence {
    public static void main(String[] args) {
        //subseq("","abc");
        //System.out.println(subsequence("","abc"));
        //subseqAscii("","abc");
        System.out.println(subsequenceAscii("","abc"));
    }
    static void subseq(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        subseq(p + ch,up.substring(1));
        subseq(p ,up.substring(1));
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////
    static ArrayList<String> subsequence(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> left = subsequence(p + ch,up.substring(1));
        ArrayList<String> right = subsequence(p ,up.substring(1));

        left.addAll(right);
        return left;
    }
///////////////////////////////////////////////////////////////////////////////////////////////////////
static void subseqAscii(String p, String up){
    if(up.isEmpty()){
        System.out.println(p);
        return;
    }

    char ch = up.charAt(0);

    subseqAscii(p + ch,up.substring(1));
    subseqAscii(p ,up.substring(1));
    subseqAscii(p + (ch+0),up.substring(1));
}
/////////////////////////////////////////////////////////////////////////////////////////////////////
    static ArrayList<String> subsequenceAscii(String p, String up){
        if(up.isEmpty()){
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);

        ArrayList<String> first = subsequenceAscii(p + ch,up.substring(1));
        ArrayList<String> second = subsequenceAscii(p ,up.substring(1));
        ArrayList<String> third = subsequenceAscii(p + (ch+0),up.substring(1));

        first.addAll(second);
        first.addAll(third);
        return first;
    }

}
