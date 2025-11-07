/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project001;

import java.util.Scanner;

/**
 *
 * @author Forex
 */
public class Project001 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int a,b,c,d;
        Scanner st = new Scanner(System.in);
        
        System.out.println("Enter Number first ");
        a = st.nextInt();
        
        System.out.println("Enter Number Second ");
        b = st.nextInt();
        
        c=a+b;
        System.out.println("Your sum is "  +c);
        
        if(c>10 && c<20)
        {
            System.out.println("Gaurab bhai nahi hai   ");
        }
        else if(c>20)
                {
                    System.out.println("Gaurab tabbu hai");    
                }
        else
        {
            System.out.println(" monty with guddu");
        }
        
        
    }
    
}
