import java.util.*;

public class JaggedSwaps_1896A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int[] a=new int[n];
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
            }
            for(int i=1;i<n-1;i++){
                if(a[i-1]<a[i] && a[i]>a[i+1]){
                    int temp=a[i];
                    a[i]=a[i+1];
                    a[i+1]=temp;
                }
            }
            boolean isSorted=true;
            for(int i=0;i<n-1;i++){
                if(a[i]>a[i+1]){
                    isSorted=false;
                    break;
                }
            }
            if(isSorted){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}