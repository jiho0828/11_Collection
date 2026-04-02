package com.kh.chap01.run;

public class Run {

	public static void main(String[] args) {
		
		// 정수값을 여러 개 다루고 싶을때 ?
		// 근데 몇개쓸지 모름 ㅋ 걍 많이 ㅋ
		
		Integers i = new Integers();
		i.add(3);
		i.add(5);
		i.add(6);
		i.add(8);
		i.add(10);
		
		System.out.println(i.get(3));
		System.out.println(i.get(5));
		System.out.println(i.get(7));
		System.out.println(i.get(2));

		
	}

}
