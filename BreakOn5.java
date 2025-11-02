package com.codegnan.Day10;
import java.util.*;
public class BreakOn5 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();

	        for (int i = 1; i <= n; i++) {
	            if (i % 5 == 0)
	                break; // stops loop at first multiple of 5
	            System.out.print(i + " ");
	        }
	        sc.close();
	    }
	}


