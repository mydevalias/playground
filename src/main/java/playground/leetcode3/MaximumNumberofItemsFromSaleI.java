package playground.leetcode3;

public class MaximumNumberofItemsFromSaleI {

    private int[][] items;
    private int[] bonus;
    private Integer[][][] memo;

    public int maximumSaleItems(int[][] items, int budget) {
        this.items = items;
        this.bonus = new int[items.length];
        for (int i = 0; i < items.length; i++) {
            for (int j = 0; j < items.length; j++) {
                if (i == j) {
                    continue;
                }
                if (items[j][0] % items[i][0] == 0) {
                    bonus[i]++;
                }
            }
        }
        this.memo = new Integer[items.length][budget + 1][2];
        return bk(0, budget, false);
    }

    private int bk(int i, int remaining, boolean currentIncluded) {
        if (i == items.length) {
            return 0;
        }
        if (remaining <= 0) {
            return 0;
        }

        int included;
        if (currentIncluded) {
            included = 1;
        } else {
            included = 0;
        }
        if (memo[i][remaining][included] != null) {
            return memo[i][remaining][included];
        }

        //branch 1
        int best = bk(i + 1, remaining, false);

        int price = items[i][1];
        if (price <= remaining) {
            int with = 1;
            if (!currentIncluded) {
                with += bonus[i];
            }
            int current = with + bk(i, remaining - price, true);
            if (current > best) {
                best = current;
            }
        }

        memo[i][remaining][included] = best;
        return best;
    }

}
