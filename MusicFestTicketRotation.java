package com.codegnan.arrays;

import java.util.Scanner;

public class MusicFestTicketRotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        int N = sc.nextInt(); // Number of seats
		        int Q = sc.nextInt(); // Number of queries

		        int[] tickets = new int[N];
		        for (int i = 0; i < N; i++) {
		            tickets[i] = sc.nextInt();
		        }

		        for (int q = 0; q < Q; q++) {
		            int L = sc.nextInt();
		            int R = sc.nextInt();
		            int K = sc.nextInt();

		            rotateLeft(tickets, L - 1, R - 1, K); // convert to 0-based index
		        }

		        // Print final ticket array
		        for (int i = 0; i < N; i++) {
		            System.out.print(tickets[i] + (i == N - 1 ? "\n" : " "));
		        }

		        sc.close();
		    }

		    // Function to rotate a subarray left by K positions
		    public static void rotateLeft(int[] arr, int l, int r, int K) {
		        int len = r - l + 1;
		        if (len <= 1) return; // no rotation needed

		        K = K % len; // handle full cycles

		        if (K == 0) return;

		        // Copy subarray to temporary array
		        int[] temp = new int[len];
		        for (int i = 0; i < len; i++) {
		            temp[i] = arr[l + i];
		        }

		        // Rotate left by K
		        for (int i = 0; i < len; i++) {
		            arr[l + i] = temp[(i + K) % len];
		        }
		    }
		}

	


