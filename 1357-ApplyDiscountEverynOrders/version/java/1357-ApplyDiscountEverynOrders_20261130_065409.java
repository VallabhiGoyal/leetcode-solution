// Last updated: 11/30/2026, 6:54:09 AM
1class Cashier {
2    Map<Integer, Integer> map;
3    int n;
4    int discount;
5    int[] products;
6    int[] prices;
7    int temp = 0;
8    public Cashier(int n, int discount, int[] products, int[] prices) {
9        this.n = n;
10        this.discount = discount;
11        this.products = products;
12        this.prices = prices;
13
14        map = new HashMap<>();
15
16        int m = products.length;
17        for(int i = 0; i<m; i++){
18            map.put(products[i], prices[i]);
19        }
20    }
21    
22    public double getBill(int[] product, int[] amount) {
23        double bill = 0;
24        
25        int m = product.length;
26
27        for(int i = 0; i<m; i++){
28            int id = product[i];
29            int quan = amount[i];
30
31            bill +=  map.get(id) * quan;
32        }
33
34        temp++;
35        if(temp == n){
36            temp = 0;
37            bill = bill * (100 - discount)/100;
38        }
39
40        return bill;
41    }
42}
43
44/**
45 * Your Cashier object will be instantiated and called as such:
46 * Cashier obj = new Cashier(n, discount, products, prices);
47 * double param_1 = obj.getBill(product,amount);
48 */