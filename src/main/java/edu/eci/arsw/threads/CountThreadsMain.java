/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.threads;

/**
 *
 * @author hcadavid
 */
public class CountThreadsMain {

    public static void main(String a[]){
        int a1 = 0;
        int b1 = 99;

        int a2 = 99;
        int b2 = 199;

        int a3 = 200;
        int b3 = 299;

      CountThread thread1 = new CountThread(a1, b1);
      CountThread thread2 = new CountThread(a2, b2);
      CountThread thread3 = new CountThread(a3, b3);

      thread1.start();
      thread2.start();
      thread3.start();

      /**
     *thread1.run();
        thread2.run();
        thread3.run();
        * 
        */
    
  }
  
}
