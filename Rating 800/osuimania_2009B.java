import java.util.*;

public class osuimania_2009B {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            int[] ansArr=new int[n];
            int k=0;
            while(n-- >0){
                String s=sc.next();
                for(int i=0;i<s.length();i++){
                    if(s.charAt(i)=='#'){
                        ansArr[k]=i+1;
                    }
                }
                k++;
            }
            for(int i=ansArr.length-1;i>=0;i--){
                System.out.print(ansArr[i]+" ");
            }
            System.out.println();
        }
    }
}
