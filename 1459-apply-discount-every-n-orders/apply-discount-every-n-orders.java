
class Cashier {
    int n;
    int dis;
    int[] products;
    int[] prices;
    int customerCount = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.dis = discount;
        this.products = products;
        this.prices = prices;
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double res = 0;

        for (int i = 0; i < product.length; i++) {

            // Find the price using product ID
            for (int j = 0; j < products.length; j++) {
                if (product[i] == products[j]) {
                    res += (double) prices[j] * amount[i];
                    break;
                }
            }
        }

        // Apply discount to every nth customer
        if (customerCount % n == 0) {
            res = res * (100 - dis) / 100.0;
        }

        return res;
    }
}
