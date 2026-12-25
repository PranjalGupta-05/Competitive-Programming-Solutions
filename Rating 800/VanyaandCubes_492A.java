import java.util.*;

public class VanyaandCubes_492A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int cnt=0;
        int toSubtract=0;
        while(n>=toSubtract+(cnt+1)){
            cnt++;
            toSubtract+=cnt;
            n-=toSubtract;
        }
        System.out.println(cnt);
    }
}