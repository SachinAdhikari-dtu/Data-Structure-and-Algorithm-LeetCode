import java.util.HashMap;
import java.util.Map;

class Cashier {
    int n;
    int counter;
    int discount;
    Map<Integer, Integer> priceById;   // product id -> price

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.counter = 0;
        this.priceById = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceById.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double ans = 0;
        counter++;

        for (int i = 0; i < amount.length; i++) {
            ans += priceById.get(product[i]) * amount[i];
        }

        if (counter % n == 0) {
            return ans * ((100.0 - discount) / 100.0);
        }
        return ans;
    }
}