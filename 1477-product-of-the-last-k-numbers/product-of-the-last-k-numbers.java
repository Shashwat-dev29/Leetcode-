// class ProductOfNumbers {
//    List<Integer> list=new ArrayList<>();
  
  
//     public ProductOfNumbers() {
        
//     }
    
//     public void add(int num) {
//        list.add(num);
      
//     }
    
//     public int getProduct(int k) {
//          int prod=1;
//        for(int x=list.size()-1;x>=list.size()-k;x--)
//        {
//         prod=list.get(x)*prod;;
//        }
//        return prod;
//     }
// }

// /**
//  * Your ProductOfNumbers object will be instantiated and called as such:
//  * ProductOfNumbers obj = new ProductOfNumbers();
//  * obj.add(num);
//  * int param_2 = obj.getProduct(k);
//  */


class ProductOfNumbers {
    private List<Integer> prefix = new ArrayList<>();

    public ProductOfNumbers() {
        prefix.add(1);
    }
    
    public void add(int num) {
        if (num == 0) {
            prefix.clear();
            prefix.add(1);
        } else {
            prefix.add(prefix.get(prefix.size() - 1) * num);
        }
    }
    
    public int getProduct(int k) {
        int n = prefix.size();
        if (k >= n) {
            return 0;
        }
        return prefix.get(n - 1) / prefix.get(n - 1 - k);
    }
}
