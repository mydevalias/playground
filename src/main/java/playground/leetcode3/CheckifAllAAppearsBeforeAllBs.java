package playground.leetcode3;

public class CheckifAllAAppearsBeforeAllBs {

    public boolean checkString(String s) {
        int b = s.indexOf('b');
        if (b == -1) {
            return true;
        }
        String second = s.substring(b);
        return !second.contains("a");
    }

}
