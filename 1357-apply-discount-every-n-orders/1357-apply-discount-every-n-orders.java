class Cashier {
    private int count = 0;
    private int n;
    private int discount;
    private Map<Integer, Integer> priceMap = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        count++;
        double total = 0;
        for (int i = 0; i < product.length; i++) {
            total += priceMap.get(product[i]) * amount[i];
        }
        return count % n == 0 ? total * (100 - discount) / 100.0 : total;
    }
}
