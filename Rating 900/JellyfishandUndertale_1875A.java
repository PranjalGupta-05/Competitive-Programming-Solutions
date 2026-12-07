import java.util.*;

public class JellyfishandUndertale_1875A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int n=sc.nextInt();
            // int[] arr=new int[n];
            int ans=0;
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                ans+=Math.min(x, a);
            }
            System.out.println(ans+(b-1));
        }
    }
}