package appArray;

import java.util.Scanner;

public class AppArray {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		float[] arrayA = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 10, 20};
		float[] arrayB = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 10, 20};
		float[] arrayC = new float[20];
		
		for(int i = 0; i < 20; i++) {
			
			arrayC[i] = arrayA[i] * arrayB[20-i];
			
			System.out.println(i+1+" - "+arrayC[i]);
		}
		
	}
	
}
