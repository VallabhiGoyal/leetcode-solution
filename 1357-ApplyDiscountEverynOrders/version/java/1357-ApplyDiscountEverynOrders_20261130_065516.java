// Last updated: 11/30/2026, 6:55:16 AM
1class Cashier {
2    Map<Integer, Integer> map;
3    int n;
4    int discount;
5    int temp = 0;
6    public Cashier(int n, int discount, int[] products, int[] prices) {
7        this.n = n;
8        this.discount = discount;
9
10        map = new HashMap<>();
11
12        int m = products.length;
13        for(int i = 0; i<m; i++){
14            map.put(products[i], prices[i]);
15        }
16    }
17    
18    public double getBill(int[] product, int[] amount) {
19        double bill = 0;
20        
21        int m = product.length;
22
23        for(int i = 0; i<m; i++){
24            int id = product[i];
25            int quan = amount[i];
26
27            bill +=  map.get(id) * quan;
28        }
29
30        temp++;
31        if(temp == n){
32            temp = 0;
33            bill = bill * (100 - discount)/100;
34        }
35
36        return bill;
37    }
38}
39
40/**
41 * Your Cashier object will be instantiated and called as such:
42 * Cashier obj = new Cashier(n, discount, products, prices);
43 * double param_1 = obj.getBill(product,amount);
44 */