import java.util.*;

public class DeletionGame_2301A {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            List<Integer> arr=new ArrayList<>();
            for(int i=0;i<n;i++){
                arr.add(sc.nextInt());
            }
            List<Integer> temp=new ArrayList<>();
            Collections.sort(arr);
            int cnt=0;
            for(int i=0;i<n;i++){
                for(int j=0;j<n;j++){
                    temp.add(arr.get(i)+arr.get(j));
                }
            }
            Collections.sort(temp);
            for(int i=n-1;i>=0;i--){
                if(Collections.binarySearch(temp, arr.get(i))>=0){
                    cnt++;
                }
            }
            System.out.println(cnt);
        }
        sc.close();
    }
}