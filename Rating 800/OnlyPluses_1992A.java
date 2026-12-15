import java.util.*;

public class OnlyPluses_1992A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int a=sc.nextInt();
            int b=sc.nextInt();
            int c=sc.nextInt();
            int changeTimes=5;
            int maxi=Math.max(a,Math.max(b,c));
            int mini=Math.min(a,Math.min(b,c));
            while(changeTimes>0){
                // if(maxi==mini){
                //     if(mini==a){
                //         a++;
                //     }
                //     else if(mini==b){
                //         b++;
                //     }
                //     else{
                //         c++;
                //     }
                // }
                if(mini==a){
                    a++;
                }
                else if(mini==b){
                    b++;
                }
                else{
                    c++;
                }
                mini=Math.min(a,Math.min(b,c));
                maxi=Math.max(a,Math.max(b,c));
                changeTimes--;
            }
            System.out.println(a*b*c);
        }
    }
}