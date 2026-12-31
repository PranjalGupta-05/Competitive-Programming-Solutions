import java.util.*;

public class Raspberries_1883C {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int mini=Integer.MAX_VALUE;
            int odd=0;
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                int rem=x%k;
                if(rem%2==1){
                    odd++;
                }
                if(rem!=0){
                    mini=Math.min(mini, k-rem);
                }
                else{
                    mini=0;
                }
            }
            if(k==4){
                if(odd==n){
                    mini=Math.min(mini, 2);
                }
                else if(odd==n-1){
                    mini=Math.min(mini, 1);
                }
                else{
                    mini=0;
                }
            }
            System.out.println(mini);
        }
    }
}