class Cashier {
    private final int n;
    private final int discount;
    private int count = 0;
    private final int[] priceMap = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceMap[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0.0;
        for (int i = 0; i < product.length; i++) {
            total += priceMap[product[i]] * amount[i];
        }
        if (count % n == 0) {
            total *= (100.0 - discount) / 100.0;
        }
        return total;
    }
}