import java.util.*;

public class BalancedArray_1343A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            StringBuilder sb=new StringBuilder();
            if(n%4!=0){
                sb.append("NO\n");
            } 
            else{
                sb.append("YES\n");
                int half=n/2;
                for(int i=2;i<=n;i+=2){
                    sb.append(i).append(" ");
                }
                for(int i=1;i<n-1;i+=2){
                    sb.append(i).append(" ");
                }
                sb.append((n-1)+half).append("\n");
            }
            System.out.print(sb.toString());
        }
    }
}