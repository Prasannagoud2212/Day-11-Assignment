package com.codegnan.arrays;

import java.util.Scanner;

public class MaximumProfitRange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int n = sc.nextInt(); // Number of days
		        int q = sc.nextInt(); // Number of queries

		        int[] arr = new int[n];
		        for (int i = 0; i < n; i++) {
		            arr[i] = sc.nextInt();
		        }

		        for (int query = 0; query < q; query++) {
		            int L = sc.nextInt(); // 1-based index
		            int R = sc.nextInt();

		            int maxSum = kadane(arr, L - 1, R - 1); // Convert to 0-based
		            System.out.println(maxSum);
		        }

		        sc.close();
		    }

		    // Kadane's algorithm on subarray arr[l..r]
		    public static int kadane(int[] arr, int l, int r) {
		        int maxEndingHere = arr[l];
		        int maxSoFar = arr[l];

		        for (int i = l + 1; i <= r; i++) {
		            maxEndingHere = Math.max(arr[i], maxEndingHere + arr[i]);
		            maxSoFar = Math.max(maxSoFar, maxEndingHere);
		        }

		        return maxSoFar;
		    }
		}
			    
			

	


