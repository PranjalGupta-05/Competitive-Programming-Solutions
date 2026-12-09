import java.util.*;

public class LessorEqual_977C{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int l=1, r=1000000000;
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            int cnt=0;
            for(int i=0;i<n;i++){
                if(arr[i]<=mid){
                    cnt++;
                }
            }
            if (cnt==k){
                ans=mid;
                break;
            } 
            else if(cnt<k){
                l=mid+1;
            } 
            else{
                r=mid-1;
            }
        }
        System.out.println(ans);
    }
}
