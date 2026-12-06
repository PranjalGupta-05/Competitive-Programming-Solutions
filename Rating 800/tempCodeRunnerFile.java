else if(y1==y2){
                int area=Math.abs(x1-x2)*Math.abs(x3-x4);
                System.out.println(area);
            }
            else if(y2==y3){
                int area=Math.abs(x2-x3)*Math.abs(x1-x4);
                System.out.println(area);
            }
            else if(y3==y4){
                int area=Math.abs(x3-x4)*Math.abs(x1-x2);
                System.out.println(area);
            }
            else if(y4==y1){
                int area=Math.abs(x1-x4)*Math.abs(x2-x3);
                System.out.println(area);
            }
            else{
                System.out.println(-1);
            }