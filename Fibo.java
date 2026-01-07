import java.util.*;
public class Fibo {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n1=0;
        int n2=1;
        int upto=sc.nextInt();
        System.out.print("0" + "1");
        while(upto>0){
            int n3=n1+n2;
            System.out.print(n3);
            n2=n3;
            n1=n2;
            upto--;
        }
    }
}
