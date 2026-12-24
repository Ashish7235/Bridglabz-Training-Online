public class ZoneOverlapped {
    public static void main(String[] args) {
        int x1=0;
        int y1=0;
        int x2=5;
        int y2=5;

        int x3=3;
        int y3=3;
        int x4=8;
        int y4=8;

        int width=Math.min(x2,x4) -Math.max(x1,x3);

        int height=Math.min(y2,y4) -Math.max(y1,y3);

        if(width>0 && height>0){
            System.out.println("Zone overlap");
            int area=height*width;
            System.out.println("area : "+area);

        }
        else{
            System.out.println("Zone not overlap");
        }
    }
}
