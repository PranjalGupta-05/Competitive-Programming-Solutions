import java.util.*;

public class LineTrip_1901A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int x=sc.nextInt();
            int[] arr=new int[n];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int maxFuel=arr[0]-0;
            for(int i=1;i<n-1;i++){
                if(arr[i+1]-arr[i]>maxFuel){
                    maxFuel=arr[i+1]-arr[i];
                }
            }
            if(arr[n-1]<x){
                maxFuel=Math.max(maxFuel, 2*(x-arr[n-1]));
            }
            System.out.println(maxFuel);
        }
        sc.close();
    }
}
