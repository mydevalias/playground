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
            boolean check = canBeFriends(p1, p2, restrictions, ud);
            if (check) {
                ud.merge(p1, p2);
                ans[i] = true;
            } else {
                ans[i] = false;
            }

        }

        return ans;
    }

    private boolean canBeFriends(int p1, int p2, int[][] restrictions, UnionFind ud) {
        for (int res[] : restrictions) {
            int r1 = ud.findParent(res[0]);
            int r2 = ud.findParent(res[1]);
            if (r1 == p1 && r2 == p2) {
                return false;
            }
            if (r1 == p2 && r2 == p1) {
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

        void merge(int x, int y) {
            int p1 = findParent(x);
            int p2 = findParent(y);
            if (p1 == p2) {
                return;
            }
            parents[p1] = p2;
        }
    }
}
