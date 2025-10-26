package com.codegnan.arrays;

import java.util.Scanner;

public class LibraryFineCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // Number of books
		        int Q = sc.nextInt(); // Number of queries

		        int[] fines = new int[N];
		        for (int i = 0; i < N; i++) {
		            fines[i] = sc.nextInt();
		        }

		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt();
		            int R = sc.nextInt();
		            int T = sc.nextInt();

		            int sum = 0;
		            for (int i = L - 1; i <= R - 1; i++) { // 1-based to 0-based
		                sum += fines[i];
		            }

		            // Cap sum at threshold T if exceeded
		            if (sum > T) sum = T;

		            System.out.println(sum);
		        }

		        sc.close();
		    }
		}
		
		        
	


