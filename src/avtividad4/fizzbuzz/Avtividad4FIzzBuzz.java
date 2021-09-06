/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package avtividad4.fizzbuzz;

import java.util.Scanner;

/**
 *
 * @author Jorge Orlando Vera
 */
public class Avtividad4FIzzBuzz {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

	System.out.println("Ingrese la cantidad de digitos que desea revisar: ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        
        for (byte i=1; i<=n; i++)
        {
            if (i % 3 == 0 || i % 5 == 0)
            {
                if (i % 3 != 0)
                {
                    System.out.println("Buzz");
                }
                else if (i % 5 != 0)
                {
                    System.out.println("Fizz");
                }
                else
                {
                    System.out.println("FizzBuzz");
                }
            }
            else
            {
                System.out.println(i);
            }
        }
    }
   
}