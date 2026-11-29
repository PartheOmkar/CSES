package com.introductoryProblems;

import java.util.Scanner;

public class GridPathDescription {

	public static int findWays(int row, int col, int index, String givenPath, int[][] visited) {
		
		if(row == 6 && col == 0 && index == givenPath.length()) {
			System.out.println("hello");
			return 1;
		}
		
		if(row > 6 || col > 6 || row < 0 || col < 0 || index >= givenPath.length() || visited[row][col]==1) {
			return 0;
		}
		
		int count = 0;
		char move = givenPath.charAt(index);
		visited[row][col] = 1;
		//left
		if(move == '?' || move =='L') {
			count += findWays(row, col-1, index+1, givenPath, visited);
		}
		
		//right
		if(move == '?' || move =='R') {
			count +=findWays(row, col+1, index+1, givenPath, visited);
		}
		
		//up
		if(move == '?' || move =='U') {
			count += findWays(row-1, col, index+1, givenPath, visited);
		}
				
		//down
		if(move == '?' || move =='D') {
			count += findWays(row+1, col, index+1, givenPath, visited);
		}
		
		return count;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String givenPath = sc.nextLine();
		
		int[][] visites = new int[7][7];
		int count = findWays(0, 0, 0, givenPath, visites);
		System.out.println(count);
	}

}
