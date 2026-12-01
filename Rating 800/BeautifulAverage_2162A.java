import java.util.*;

public class BeautifulAverage_2162A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int maxi=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                int x=sc.nextInt();
                maxi=Math.max(maxi, x);
            }
            System.out.println(maxi);
        }
        sc.close();
    }
}