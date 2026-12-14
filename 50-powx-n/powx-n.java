class Solution {
    public double myPow(double x, int n) {
         long N= (long) n;
         if(N<0){
            return 1/pow(x,-N);
         }
         return  pow(x,N);
        
    }
    private double pow(double x,long n){
        if(n==0)return 1;
        if(n==1)return x;
         double half=pow(x,n/2);
         if(n%2==0){
            return half*half;
         }
        return half*half*x;
    }
}