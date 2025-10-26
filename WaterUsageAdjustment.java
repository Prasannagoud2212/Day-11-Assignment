package com.codegnan.arrays;

import java.util.Scanner;

public class WaterUsageAdjustment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        // Input: number of stations and queries
		        int N = sc.nextInt();
		        int Q = sc.nextInt();

		        int[] usage = new int[N];
		        for (int i = 0; i < N; i++) {
		            usage[i] = sc.nextInt();
		        }

		        // Process each query
		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt();
		            int R = sc.nextInt();
		            int X = sc.nextInt();

		            // Apply adjustment to range L to R (1-based indexing)
		            for (int i = L - 1; i <= R - 1; i++) {
		                usage[i] += X;
		                if (usage[i] < 0) usage[i] = 0; // Ensure no negative value
		            }
		        }

		        // Output final water usage
		        for (int i = 0; i < N; i++) {
		            System.out.print(usage[i] + (i == N - 1 ? "\n" : " "));
		        }

		        sc.close();
		    }
		}

	


