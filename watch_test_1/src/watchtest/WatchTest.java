/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package watchtest;

import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class WatchTest {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        
        watch time = new watch(0,0,0);
        time.display();
        watch time1 = new watch(0,12,20);
        time1.display();
        watch time2 = new watch(11,0,0);
        
        
        System.out.println("change the time");
        int hour = ss.nextInt();
        time.sethour(hour);
        System.out.println("change the min");
        int min = ss.nextInt();
        time.setmin(min);
        System.out.println("change the sec");
        int sec = ss.nextInt();
        time.setsec(sec);
        
        time.display();
       
}
   
    
}
    
    
    
    
    
    

