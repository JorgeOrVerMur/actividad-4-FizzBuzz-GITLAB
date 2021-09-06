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
public class profesor {
	public static void main(String[] args) {
	    System.out.println("UFPS-My first effective software");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        getFizzbuzz(n);
	}
	
	public static void getFizzbuzz(int n)
	{
	    
	    if (n<=0)
	        throw new RuntimeException("Invalid data");
	 for (int i = 1; i <= n; i++) {

        if (i % 3 == 0 && i % 5 == 0)
            System.out.println(i+"=fizzbuzz ");
        else 
                if (i % 3 == 0)
                        System.out.println(i+"=fizz ");
                    else 
                        if (i % 5 == 0) 
                            System.out.println(i+"=buzz "); 
                        else
                            System.out.println(i + " ");  
      }
	}
}