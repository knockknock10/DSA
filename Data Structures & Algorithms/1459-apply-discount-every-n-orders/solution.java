class Cashier {
    private Map<Integer,Integer> price;
    private int n ;
    private int discount;
    private int customid;

    public Cashier(int n, int discount, int[] products, int[] prices) {

            this.n = n;
            this.discount = discount;
            this.customid = 0;
            this.price = new HashMap<>();
            for(int i=0;i<products.length;i++){
                price.put(products[i],prices[i]);
            }
        

    }
    
    public double getBill(int[] product, int[] amount) {
        customid++;
        double payment = 0.0;
        for(int i=0;i<product.length;i++){
            payment+=price.get(product[i])*amount[i];
        }
        if(customid%n==0){
            payment-=(payment*discount)/100.0;
        }
        return payment;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */
