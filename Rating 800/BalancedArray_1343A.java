import java.util.*;

public class BalancedArray_1343A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int sumEven=0;
            int sumOdd=0;
            for(int i=1;i<=n;i++){
                if(i%2==0){
                    sumEven+=i;
                }
                else{
                    sumOdd+=i;
                }
            }
            if(sumEven==sumOdd){
                int[] a=new int[n];
                System.out.println("YES");
                for(int i=2;i<=n;i+=2){
                 System.out.print(i+" ");   
                }
                for(int i=1;i<n-1;i+=2){
                 System.out.print(i+" ");   
                }
                System.out.println(" ");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}