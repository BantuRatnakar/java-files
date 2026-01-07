public class Fiboprac {
    static long fib(long n){
        if(n==0||n==1){
            return n;
        }
        return fib(n-1)+fib(n-2);    
    }
    public static void main(String args[]){
        long n= 58;
        System.out.print(fib(n));
    }
}
