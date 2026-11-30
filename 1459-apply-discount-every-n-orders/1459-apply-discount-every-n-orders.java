class Cashier {
    int n ;
    int discount;
    int customerCount;
    int[] price = new int[201];

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 1;
        for (int i = 0; i < products.length; i++) {
            this.price[products[i]] = prices[i];
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += price[product[i]] * amount[i]; 
        }
        if (customerCount % n == 0) {
            bill *= (1 - (discount/100.0));
        }
        this.customerCount++;
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */