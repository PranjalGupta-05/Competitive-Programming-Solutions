import java.util.*;

public class BlackandWhiteStripe_1690D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            int maxCnt=0;
            int count=0;
            int temp=k;
            for(int i=0;i<n;i++){
                if(s.charAt(i)=='B'){
                    count++;
                }
                else if(s.charAt(i)=='W' && temp>0) {
                    temp--;
                    count++;
                }
                if(count>=k){
                    System.out.println(k-temp);
                    break;
                }
            }
        }
    }
}