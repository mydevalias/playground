package playground.leetcode3;

public class StoneRemovalGame {

    public boolean canAliceWin(int n) {
        boolean alice = false;
        int current = 10;
        while (n >= current) {
            alice = !alice;
            n = n - current;
            current--;
        }
        return alice;
    }

}
