import java.util.*;

public class ArrivaloftheGeneral_144A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        int maxIndex=0;
        int minIndex=0;
        for(int i=0;i<n;i++){
            if(a[i]>a[maxIndex]){
                max=a[i];
                maxIndex=i;
            }
            if(a[i]<=a[minIndex]){
                min=a[i];
                minIndex=i;
            }
        }
        int swap=maxIndex+(n-1-minIndex);
        if(maxIndex>minIndex){
            swap--;
        }
        System.out.println(swap);
    }
}