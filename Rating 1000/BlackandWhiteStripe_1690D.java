import java.util.*;

public class BlackandWhiteStripe_1690D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int k=sc.nextInt();
            String s=sc.next();
            int wCount=0;
            for(int i=0;i<k;i++){
                if(s.charAt(i)=='W'){
                    wCount++;
                }
            }
            int minReColour=wCount;
            for(int i=k;i<n;i++){
                if(s.charAt(i)=='W'){
                    wCount++;
                }
                if(s.charAt(i-k)=='W'){
                    wCount--;
                }
                minReColour=Math.min(minReColour,wCount);
            }
            System.out.println(minReColour);
        }
    }
}