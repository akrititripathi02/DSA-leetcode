class Solution {
    public boolean threeFibonacciSum(int n) {
    
        int a=0,b=1;
        while(a+b<=n){
            int c=a+b;
            int sum=a+b+c;
            if(sum==n) return true;
            a=b;
            b=c;
        }
        return false;
    }
}   
    