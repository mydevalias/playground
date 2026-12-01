package playground.leetcode3;

import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.HashMap;

public class ApplyDiscountEverynOrders {

    class Cashier {

        private final int n;
        private final int discount;
        private final int[] products;
        private final int[] prices;
        private final HashMap<Integer, Integer> px;
        private int current = 0;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            this.products = products;
            this.prices = prices;
            this.px = new HashMap<>();
            for (int i = 0; i < products.length; i++) {
                px.put(products[i], prices[i]);
            }
        }

        public double getBill(int[] product, int[] amount) {
            int res = 0;
            for (int i = 0; i < product.length; i++) {
                res = res + px.get(product[i]) * amount[i];
            }
            current++;
            if (current % n == 0) {
                return res * ((100 - discount) / 100.0);
            }
            return res;
        }
    }


}
