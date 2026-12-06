import java.util.*;

public class Square_1921A {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-- >0){
            int x1=sc.nextInt();
            int y1=sc.nextInt();
            int x2=sc.nextInt();
            int y2=sc.nextInt();
            int x3=sc.nextInt();
            int y3=sc.nextInt();
            int x4=sc.nextInt();
            int y4=sc.nextInt();
            if(x1==x2){
                int area=Math.abs(y1-y2)*Math.abs(y3-y4);
                System.out.println(area);
            }
            else if(x2==x3){
                int area=Math.abs(y2-y3)*Math.abs(y1-y4);
                System.out.println(area);
            }
            else if(x3==x4){
                int area=Math.abs(y3-y4)*Math.abs(y1-y2);
                System.out.println(area);
            }
            else if(x4==x1){
                int area=Math.abs(y1-y4)*Math.abs(y2-y3);
                System.out.println(area);
            }
            // else if(y1==y2){
            //     int area=Math.abs(x1-x2)*Math.abs(x3-x4);
            //     System.out.println(area);
            // }
            // else if(y2==y3){
            //     int area=Math.abs(x2-x3)*Math.abs(x1-x4);
            //     System.out.println(area);
            // }
            // else if(y3==y4){
            //     int area=Math.abs(x3-x4)*Math.abs(x1-x2);
            //     System.out.println(area);
            // }
            // else if(y4==y1){
            //     int area=Math.abs(x1-x4)*Math.abs(x2-x3);
            //     System.out.println(area);
            // }
            // else{
            //     System.out.println(-1);
            // }
        }
    }
}