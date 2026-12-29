import java.util.*;

public class AvtoBus_1679A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            long n=sc.nextLong();
            if(n%2!=0 && n<4){
                System.out.println(-1);
            }
            else{
                long a=(n+5)/6;
                long b=n/4;
                System.out.println(a+" "+b);
            }
        }
    }
}