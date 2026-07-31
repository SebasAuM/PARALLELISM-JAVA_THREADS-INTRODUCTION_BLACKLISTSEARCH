/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package edu.eci.arsw.threads;
import java.lang.*;
/**
 *
 * @author hcadavid
 */
public class CountThread extends Thread {
    public void run(){  
        Numbers(1,10);  
      } 
       public static void main(String[] args) {
         CountThread obj = new CountThread();
         obj.start();
    }
    public void Numbers (int a, int b ){
        if (a < b && a != b ) {
         for (int i = a; i<b; i++){
            System.out.println(i);
        }
        }else{
            System.err.println("Error en A y B ");
        }
    }

}

