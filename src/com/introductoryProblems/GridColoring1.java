package com.introductoryProblems;

import java.util.Scanner;

public class GridColoring1 {
	
	public static char[] temp = new char[]{'A','B','C','D'};
//	recursive function was not work gives an TLE error
//	public static char[][] calculate(int n, int m, char[][] sample, char[][] output,int row, int col){
//		
//		if(row>=n) {
//			return output;
//		}
//		
//		if(col>=m) {
//			row = row+1;
//			col = 0;
//			return calculate(n,m,sample,output,row,col);
//		}
//		
//		char current = sample[row][col];
//		char prev = 'E';
//		char prevRow = 'E';
//		
//		if(col != 0) {
//			prev  = output[row][col-1];
//		}
//		if(row != 0) {
//			prevRow = output[row-1][col];
//		}
//		
//		boolean flag = false;
//		for(char c:temp) {
//			if(current!=c && prev!=c && prevRow != c) {
//				flag = true;
//				output[row][col] = c;
//				col++;
//				return calculate(n,m,sample,output,row,col);
//			}
//		}
//		
//		if(!flag) {
//			return null;
//		}
//		
//		return output;
//	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();
		int row = sc.nextInt();
		int col = sc.nextInt();
		
		char[][] sample = new char[row][col];
		char[][] output = new char[row][col];

		for(int i=0;i<row;i++) {
			String s = sc.next();
			for(int j=0;j<col;j++) {
				sample[i][j] = s.charAt(j);
			}
		}
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				char current = sample[i][j];
				char prevCol = 'E';
				char prevRow = 'E';
				if(i != 0) {
					prevRow = output[i-1][j];
				}
				if(j != 0) {
					prevCol  = output[i][j-1];
				}
				for(char c : temp) {
					if(current!=c && prevCol !=c && prevRow != c) {
						output[i][j] = c;
					}
				}
			}
		}
		
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				sb.append(output[i][j]);
			}
			sb.append("\n");
		}
		
		System.out.println(sb.toString());

	}

}
