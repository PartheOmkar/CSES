package com.introductoryProblems;

import java.util.Scanner;

public class StringReorder {

	public static int[] alpha = new int[26];
	public static int prev = -1;
	public static int current = 0;
	
	public static boolean checkfesiblity(int len, int maxFreq) {
		if(alpha[current]<=0) {
			return false;
		}
		if(maxFreq>(len/2) && alpha[current]==maxFreq && prev!=current) {
			return true;
		}
		if(maxFreq>(len/2) || prev==current) {
			return false;
		}
		return true;
	}
	
	public static int getMaxfreq() {
		int max = 0;
		for(int i=0;i<26;i++) {
			if(max<alpha[i])
				max = alpha[i];
		}
		return max;
	}
	
	public static int getAns(int len) {
		int maxFreq = getMaxfreq();
		for(int c=0;c<26 && alpha[c]>0;c++) {
			current = c;
			if(checkfesiblity(len, maxFreq)) {
				prev = current;
				alpha[c]--;
				return c;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();
		String s = sc.nextLine();
		sc.close();
	
		int size = s.length();
		for(int i=0;i<size;i++) {
			int pos  = s.charAt(i) - 65;
			alpha[pos]++;
		}
		
		for(int i=0;i<size;i++) {
			int pos  = getAns(size-i);
			if(pos>=0) {
				char ans = (char) (pos+65);
				sb.append(ans);
			}else {
				System.out.println("-1");
				return;
			}
		}
		System.out.println(sb.toString());
	}

}
