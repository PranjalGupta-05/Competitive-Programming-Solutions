import java.util.*;

public class UnitedWeStand_1859A {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int n=sc.nextInt();
            List<Integer> b=new ArrayList<>();
            List<Integer> c=new ArrayList<>();
            int[] a=new int[n];
            int max=Integer.MIN_VALUE;
            for(int i=0;i<n;i++){
                a[i]=sc.nextInt();
                max=Math.max(max,a[i]);
            }
            for(int x:a){
                if(x==max){
                    c.add(x);
                }
                else{
                    b.add(x);
                }
            }

            if(b.isEmpty()){
                System.out.println(-1);
            } 
            else{
                System.out.println(b.size()+" "+c.size());
                for(int x : b){
                    System.out.print(x+" ");
                }
                System.out.println();
                for(int x : c){
                    System.out.print(x+" ");
                }
                System.out.println();
            }
        }
    }
}