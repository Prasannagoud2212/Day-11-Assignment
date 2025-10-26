package com.codegnan.arrays;

import java.util.Scanner;
import java.util.Arrays;

public class StoreMaxStockBalancing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // Number of items
		        int Q = sc.nextInt(); // Number of queries

		        int[] stock = new int[N];
		        for (int i = 0; i < N; i++) {
		            stock[i] = sc.nextInt();
		        }

		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt(); // 1-based index
		            int R = sc.nextInt(); // 1-based index

		            int len = R - L + 1;
		            int[] sub = new int[len];

		            // Copy subarray
		            for (int i = 0; i < len; i++) {
		                sub[i] = stock[L - 1 + i];
		            }

		            // Sort subarray to find median
		            Arrays.sort(sub);
		            int medianIndex = (len - 1) / 2; // lower middle for even length
		            int median = sub[medianIndex];

		            // Update original array with median
		            for (int i = 0; i < len; i++) {
		                stock[L - 1 + i] = median;
		            }
		        }

		        // Print final stock array
		        for (int i = 0; i < N; i++) {
		            System.out.print(stock[i] + (i == N - 1 ? "\n" : " "));
		        }

		        sc.close();
		    }
		}

	


