import java.util.*;

public class PolycarpandCoins_1551A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            if(n<3){
                if(n==1){
                    System.out.println(1+"  "+0);
                } 
                else{
                    System.out.println(0+"  "+1);
                }
            }
            else{
                if(n%3==0){
                    int q=n/3;
                    System.out.println(q+"  "+q);
                }
                else if(n%3==1){
                    int q=n/3;
                    System.out.println((q+1)+"  "+q);
                }
                else{
                    int q=n/3;
                    System.out.println(q+"  "+(q+1));
                }
            }
        }
        sc.close();
    }
}