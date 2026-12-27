import java.util.*;

public class GoalsofVictory_1877A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int sum=0;
            for(int i=0;i<n-1;i++){
                int x=sc.nextInt();
                sum+=x;
            }
            System.out.println(-1*sum);
        }
        sc.close();
    }
}