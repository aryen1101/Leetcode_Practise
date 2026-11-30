class Cashier {

    int n;
    int discount;
    int[] products;
    int[] prices;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
    }
    
    public double getBill(int[] product, int[] amount) {

        double total = 0.0;
        count++;


        for(int i = 0 ; i < product.length ; i++){

            int price = 0;

            for(int j = 0 ; j < products.length ; j++){

                if(product[i] == this.products[j]){
                    price += this.prices[j];
                    break;
                }
            }

            int curr = amount[i] * price;

            total += curr;


        }

        if(count % n == 0){

            total = total * (100.0 - discount) / 100.0;
        }

        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */