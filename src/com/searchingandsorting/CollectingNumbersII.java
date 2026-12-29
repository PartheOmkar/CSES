package com.searchingandsorting;

import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class CollectingNumbersII {

	private static class Reader { 
        final private int BUFFER_SIZE = 1 << 16; 
        private DataInputStream din; 
        private byte[] buffer; 
        private int bufferPointer, bytesRead; 
  
        public Reader() 
        { 
            din = new DataInputStream(System.in); 
            buffer = new byte[BUFFER_SIZE]; 
            bufferPointer = bytesRead = 0; 
        } 
  
        public int nextInt() throws IOException 
        { 
            int ret = 0; 
            byte c = read(); 
            while (c <= ' ') { 
                c = read(); 
            } 
            boolean neg = (c == '-'); 
            if (neg) 
                c = read(); 
            do { 
                ret = ret * 10 + c - '0'; 
            } while ((c = read()) >= '0' && c <= '9'); 
  
            if (neg) 
                return -ret; 
            return ret; 
        } 
  
        private void fillBuffer() throws IOException 
        { 
            bytesRead = din.read(buffer, bufferPointer = 0, 
                                 BUFFER_SIZE); 
            if (bytesRead == -1) 
                buffer[0] = -1; 
        } 
  
        private byte read() throws IOException 
        { 
            if (bufferPointer == bytesRead) 
                fillBuffer(); 
            return buffer[bufferPointer++]; 
        } 
  
        public void close() throws IOException 
        { 
            if (din == null) 
                return; 
            din.close(); 
        } 
    } 
	
	public static void main(String[] args)throws IOException {
		Reader rd = new Reader();
		int n = rd.nextInt();
		int m = rd.nextInt();
		
		int[] numbers = new int[n+1];
		int[] positions = new int[n+1];
		
		for(int i=0;i<n;i++) {
			numbers[i+1] = rd.nextInt();
			positions[numbers[i+1]] = i+1;
		}
		
		int count = 1;
		
		for(int i=1;i<n;i++) {
			if(positions[i]>positions[i+1]) {
				count++;
			}
		}

		StringBuilder sb = new StringBuilder();
		int x,y,a,b;
		int[] pre = new int[6];
		int[] post = new int[6];
		while(m-->0) {
			x  = rd.nextInt();
			y = rd.nextInt();
			a = numbers[x] < numbers[y] ? numbers[x]:numbers[y];
			b = numbers[x] > numbers[y] ? numbers[x]:numbers[y];

			if(a==b) {
				sb.append(count).append('\n');
				continue;
			}
//			pre-calculation 
			int len = 0;
			if(a!=1) {
				pre[len++] = positions[a-1];
			}
			pre[len++] = positions[a];
			pre[len++] = positions[a+1];
			
			if(b-a!=1) {
				pre[len++] = positions[b-1];
				pre[len++] = positions[b];
			}
			if(b!=n) {
				pre[len++] = positions[b+1];
			}
//			swap numbers
			int temp = positions[numbers[x]];
			positions[numbers[x]] = positions[numbers[y]];
			positions[numbers[y]] = temp;
			
			temp = numbers[x];
			numbers[x] = numbers[y];
			numbers[y] = temp;
//			post calculate
			int idx = 0;
			if(a!=1) {
				post[idx++] = positions[a-1];
			}
			post[idx++] = positions[a];
			post[idx++] = positions[a+1];
			if(b-a!=1) {
				post[idx++] = positions[b-1];
				post[idx++] = positions[b];
			}
			if(b!=n) {
				post[idx++] = positions[b+1];
			}
//			do the count calculation
			for(int i=0;i<len-1;i++) {
				if(pre[i] < pre[i+1] && post[i] > post[i+1]) {
					count++;
				}
				if(pre[i] > pre[i+1] && post[i] < post[i+1]) {
					count--;
				}
			}
			
			sb.append(count).append('\n');
		}
		rd.close();
		
		BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out));
        out.write(sb.toString());
        out.flush();
	}

}
