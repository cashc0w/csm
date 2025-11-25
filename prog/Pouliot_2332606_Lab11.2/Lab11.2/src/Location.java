public class Location {
    public static int row;
    public static int column;
    public static double maxValue;
    
    
    Location(int maxR, int maxC, double max){
        row=maxR; column=maxC; maxValue=max;
    }
    public static Location locateLargest(double[][] a){
        double max=a[0][0];
        int maxR=0, maxC=0;
        for(int i=0;i<a.length;i++){
            for(int i2=0; i2<a[i].length; i2++){
                if(a[i][i2]>max){
                    max=a[i][i2];
                    maxR=i; maxC=i2;
                }
            }
        }
        Location locationLargest=new Location(maxR, maxC, max);
        return locationLargest;
    }
    
    
}
