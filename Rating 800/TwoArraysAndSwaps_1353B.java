import java.util.*;

public class TwoArraysAndSwaps_1353B {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int[] a=new int[n];
            int[] b=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            for(int i=0;i<n;i++){
                b[i]=sc.nextInt();
            }
            Arrays.sort(a);
            Arrays.sort(b);
            int totalSum=0;
            for(int i=0;i<n;i++){
                if(a[i]<b[n-i-1] && k>0){
                    totalSum+=b[n-i-1];
                    k--;
                }
                else{
                    totalSum+=a[i];
                }
                
            }
            System.out.println(totalSum);
        }
    }
}