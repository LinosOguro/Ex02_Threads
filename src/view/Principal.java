package view;

import java.util.*;
import controller.SomaThread;

public class Principal {

	public static void main(String[] args) {
		int[][] m = new int[3][5];
		Random rd = new Random();

		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 5; j++) {
				m[i][j] = rd.nextInt(50) + 1;
			}
		}				
		System.out.println("Matriz: ");
		for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }
		
		for (int i = 0; i < 3; i++) {
			SomaThread t = new SomaThread(m[i], i);
			t.start();
		}

	}

}
