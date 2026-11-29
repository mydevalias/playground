package playground.leetcode3;

public class ProcessRestrictedFriendRequests {

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        boolean[] ans = new boolean[requests.length];
        UnionFind ud = new UnionFind(n);
        for (int i = 0; i < requests.length; i++) {
            int x = requests[i][0];
            int y = requests[i][1];

            int p1 = ud.findParent(x);
            int p2 = ud.findParent(y);
            boolean check = canBeFriends(p1, p2, restrictions);
            if (check) {
                ans[i] = ud.merge(p1, p2);
            } else {
                ans[i] = false;
            }

        }

        return ans;
    }

    private boolean canBeFriends(int p1, int p2, int[][] restrictions) {
        for (int res[] : restrictions) {
            if (res[0] == p1 && res[1] == p2) {
                return false;
            }
            if (res[0] == p2 && res[1] == p1) {
                return false;
            }
        }
        return true;
    }

    private class UnionFind {
        int[] parents;

        public UnionFind(int n) {
            parents = new int[n];
            for (int i = 0; i < n; i++) {
                parents[i] = i;
            }
        }

        int findParent(int x) {
            if (parents[x] == x) {
                return x;
            }
            return findParent(parents[x]);
        }

        boolean merge(int x, int y) {
            int p1 = findParent(x);
            int p2 = findParent(y);
            if (x == y) {
                return false;
            }
            parents[p1] = p2;
            return true;
        }
    }
}
