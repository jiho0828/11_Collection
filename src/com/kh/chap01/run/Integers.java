package com.kh.chap01.run;

import java.util.Arrays;

public class Integers {

	private int[] integers;
	private int size;
	
	public Integers() {
		integers = new int[3];
	}
	
	public void add(int element) {
		if(integers.length == size +1) {
			integers = Arrays.copyOf(integers, (integers.length * 2));
		}
		integers[size++] = element;
	}
	
	public int get(int index) {
		if (integers.length-1 < index) {
			throw new  ArrayIndexOutOfBoundsException();
		}
		return integers[index];
		
		
	}
	
}
	
	
	
	
