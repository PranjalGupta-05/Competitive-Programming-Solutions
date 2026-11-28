import java.util.*;

public class SkiResort_1840C{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            int q=sc.nextInt();
            long ans=0;
            long currentConsecutive=0; 
            for(int i=0;i<n;i++){
                int temp=sc.nextInt();
                if(temp<=q){
                    currentConsecutive++;
                } 
                else{
                    if(currentConsecutive>=k){
                        long count=currentConsecutive-k+1;
                        ans+=(count*(count+1))/2;
                    }
                    currentConsecutive=0;
                }
            }
            if(currentConsecutive>=k){
                long count=currentConsecutive-k+1;
                ans+=(count*(count+1))/2;
            }
            
            System.out.println(ans);
            
        }
    }
}