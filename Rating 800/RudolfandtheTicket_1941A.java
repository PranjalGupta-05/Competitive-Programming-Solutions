import java.util.*;

public class RudolfandtheTicket_1941A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            int k=sc.nextInt();
            int[] arr=new int[n];
            int[] arr2=new int[m];
            int cnt=0;
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<m;i++){
                arr2[i]=sc.nextInt();
            }
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    if(arr[i]+arr2[j]<=k){
                        cnt++;
                    }
                }
            }
            System.out.println(cnt);
        }
    }
}