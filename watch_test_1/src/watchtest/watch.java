
package watchtest;


public class watch {
    
    private int min;
    private int hour;
    private int sec;
     public watch(int hour,int min,int sec){
         this.sec=sec;
         this.min=min;
         this.hour=hour;
         
     }
    
    public watch(){
        this(0,0,0);//
    }
    public watch(int sec,int min){
        this(0,min,sec);//
    }
    
    public watch(int hour){
        this(hour,0,0);//
    }
    
    
    public void setsec(int sec){
        this.sec=sec;
        
    }
    public int getsec(){
        return sec;
    }
    public void setmin(int min){
        this.min=min;
    }
    
    public int getmin(){
        return min;
    }
    public void sethour(int hour){
        this.hour=hour;
    }
    
    public int gethour(){
        return hour;
    }
    
    public void display(){
        
        System.out.println(gethour()+":"+getmin()+":"+getsec());  
        
        
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
