import java.util.*;
public class Auto {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int mul=n*n;
        int cnt =0;
        while(mul!=0){
             mul=mul/10;
             cnt+=1;
        }
        if(cnt>0){
             int sto = mul/n;
        }
    }
}