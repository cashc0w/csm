public class Time {
    private int hour;
    private int minute;
    private int second;
    Time(){
        double elapsedTime=System.currentTimeMillis();
        hour=(int)(elapsedTime/1000/60/60%24);
        minute=(int)(elapsedTime/1000/60%60);
        second=(int)(elapsedTime/1000%60);
    }
    Time(long elapsedTime){
        hour=(int)(elapsedTime/1000/60/60%24);
        minute=(int)(elapsedTime/1000/60%60);
        second=(int)(elapsedTime/1000%60);
    }
    Time(int h, int m, int s){
        hour=h; minute=m; second=s;
    }
    public int getH(){
        return hour;
    }
    public int getM(){
        return minute;
    }
    public int getS(){
        return second;
    }
    public void setTime(long elapsedTime){
        hour=(int)(elapsedTime/1000/60/60%24);
        minute=(int)(elapsedTime/1000/60%60);
        second=(int)(elapsedTime/1000%60);
    }
    
}
