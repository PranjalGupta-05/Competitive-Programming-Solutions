import java.util.*; 

public class StableWall_2305B {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            int m=sc.nextInt();
            String[] a=new String[n];
            for(int i=0;i<n;i++){
                a[i]=sc.next();
            }
            boolean flag=true;
            Arrays.sort(a, (s1, s2) -> {
                int cnt1=0;
                int cnt2=0;
                for(int j=0;j<m;j++){
                    if(s1.charAt(j) == '#'){
                        cnt1++;
                    }
                    if(s2.charAt(j) == '#'){
                        cnt2++;
                    }
                }
                return Integer.compare(cnt1, cnt2);
            });
            for(int i=0;i<n-1;i++){
                for(int j=0;j<m;j++){
                    if(a[i].charAt(j) == '#' && a[i+1].charAt(j) != '#'){
                        flag=false;
                        break;
                    }
                }
            }
            if(flag){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}