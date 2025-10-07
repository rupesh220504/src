package callLog;

public class CallDetails {
    private String calldetail;
    void set(String cd){
        calldetail=cd;
    }
    int getID(String part1){
        return Integer.parseInt(part1);
    }

    long getNumber(String part2){
        return Long.parseLong(part2);
    }
    float getDuration(String part3) {
        return Float.parseFloat(part3);
    }
}
