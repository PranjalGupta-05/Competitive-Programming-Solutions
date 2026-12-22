import java.util.*;

public class JzzhuandChildren_450A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        int maxRounds=0;
        int lastChild=0;
        for(int i=1;i<=n;i++){
            int a=sc.nextInt();
            int rounds=(a+m-1)/m;
            if(rounds>=maxRounds){
                maxRounds=rounds;
                lastChild=i;
            }
        }
        System.out.println(lastChild);
    }
}