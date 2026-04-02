package com.kh.chap02.run;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.kh.chap02.vo.Plant.Plant;

public class Run {

	public static void main(String[] args) {

		/*
		 * 자바의 컬렉션 (Collection Framework)
		 * 
		 * 추상적자료형 (Abstract Type) -> Interface + 구현체 -> Class + 알고리즘 -> method
		 * 
		 * 배열과 컬렉션의 차이점
		 * 
		 * 배열 1. 배열 사용시 크기 할당 해야함 -> 한번 지정된 크기는 못바꿈 2. 배열 중간 위치에 새로운 요소를 추가하거나 삭제할 때
		 * 기존값을 밀거나 떙기는 코드를 써야함
		 * 
		 * 컬렉션 1. 크기의 제약이 자유로움 -> 처음 컬렉션을 사용할 때 크기를 지정하지 않아도 사용 가능 -> 만약 요소가 추가되면서 크기를
		 * 넘어서는 상황이 발생하면 알아서 확장 2. 중간에 요소를 추가하거나 삭제하는 경우 기존값을 밀거나 땡기는 코드가 이미 구현 -> 그때그때
		 * 필요한 메서드를 호출해서 사용함됨
		 * 
		 * - 중립 - 배열의 경우 같은 타입의 자료형만 사용할 수 있음 - 컬렉션의 경우 여러 타입의 데이터를 사용할 수 있음 : 같은 타입의
		 * 데이터만 묶어서도 사용 가능
		 * 
		 * 사용할 데이터의 개수가 명확히 정해져 있고 조화의 목적 -> 배열 데이터들의 추가 수정 삭제가 빈번하게 일어남 -> 컬렉션
		 * 
		 * 개념적인 컬렉션 종류 -List 계열 : 다루고자 하는 값(Value)만 저장 / 저장 시 순서 유지(Index), 중복값 허용 ->
		 * LinkedList, ArrayList, Vactor -> ArrayList
		 * 
		 * -Set 계열 : 다루려고 하는 값(Value)만 저장 / 저장 시 순서 유지 x 중복값 허용 x -> Treeset, Hashset ->
		 * hashSet
		 * 
		 * -Map 계열 : 키(key) - 값(Value) 세트로 저장 / 저장 시 순서 유지 x, 키 중복 x / 값 중복 o ->
		 * HashMap, TreeMap. MultiValueMap -> HashMap
		 */

		// ArrayList
		// ArrayList 생성방법
		// ArrayList 식별자 = new ArrayList(); -> 기본크기 10칸
		// ArrayList 식별자 = new ArrayList(정수); -> 크기가 정수값으로 정해짐

		ArrayList plants = new ArrayList(3);
		Plant[] plantss = new Plant[3];

		System.out.println(plantss);
		System.out.println(plants);

		plantss[0] = new Plant("서양란", "호접란");
		plantss[1] = new Plant("동양란", "황룔관");
		plantss[2] = new Plant("관엽", "금전수");
		// plantss[3] = new Plant("꽃", "벚꽃");

		System.out.println(Arrays.toString(plantss));

		plants.add(new Plant("서양란", "호접란"));
		plants.add(new Plant("동양", "황룡관"));
		plants.add(new Plant("관엽", "금전수"));
		// plants.add(new Plant("벚꽃", "꽃"));
		plants.add("식물 피니시맨");
		System.out.println(plants);

		// 기본 object[]의 크기를 넘어서는 요소를 추가할 경우
		// System.arraycopy메소드를 호출해서 깊은 복사로 더 큰 배열을 할당함
		// object 타입으로 요소를 관리하기 때문에 여러 자료형의 요소를 하나의 리스트에 요소로 사용할 수 있음
		
		// LinkedList list;
		
		// add 메소드 오버로딩 엄청 잘되어있음
		// add(int index, E e) : List의 index에 전달할 요소 추가
		plants.add(0, "식물시작맨");
		plants.add(3, new Plant("관엽", "홍콩야자"));
		System.out.println(plants);
		// 중간 위치에 요소를 추가했을 때 기존 요소를 한 칸씩 뒤로 밀어주는 코드 구현되있
		
		// 2. 요소를 수정하는 메소드
		// set(int index, E e) : List의 index위치에 값을 전달할 요소(e)로 set해주는 메소드
		plants.set(0,  "시작맨");
		System.out.println(plants);
		
		// 3. 요소 삭제
		// remove(int index) : List의 index위치에 담긴 요소를 삭제하는 메소드
		plants.remove(0);
		// plants.remove(5);
		// IndexOutOfBoundsException == index값을 잘 고려해서 인자값을 전달해야함
		
		// 4. 리스트의 크기를 반환받기
		// size() : 리스트에 담겨있는 요소의 개수
		System.out.println(plants.size());
		
		// 5. List의 해당 index 위치에 담긴 요소를 반환받는 메소드
		// get(int index) : E
		System.out.println(plants.toString());
		Plant p = (Plant)plants.get(0); 
		System.out.println(p);
		
		// 2번 인덱스에 위치한 식물의 타입 값을 스트링형 변수에 대입해서 활용하고 싶삼
		String hongkongTree = ((Plant)plants.get(2)).getType();
		System.out.println(hongkongTree);
		
		for(int i = 0; i < plants.size(); i++) {
			System.out.println("식물 종류 : " + ((Plant)plants.get(i)).getName	());
		}
		
		for(Object plant : plants) {
			System.out.println(plant.toString()); // 동적 바인딩
		}
		
		// 6. 리스트 자르기
		// subList(int index1, int index2) : List
		// index1부터 index2까지으 ㅣ요소를 추출해서 새로운 리스트를 반환
		List sub = plants.subList(0,  2);
		System.out.println(sub);
		
		// 7. 리스트에다 요소 마구 추가
		// addAll(collection c) : 해당 리스트에 다른 컬렉션에 있는 요소들을 마구 추가해주는 메소드
		plants.addAll(sub);
		System.out.println(plants); // 리스트는 데이터값(value)이 중복될 수 있삼
		
		// 8. 리스트에 현재 요소가 있는지 없는지 판별하는 메소드
		// isEmpty() : 리스트에 요소가 존재하지 않는다면 true 한개라도있으면 false
		System.out.println(plants.isEmpty());
		
		plants.clear();
		
		System.out.println(plants);
		System.out.println(plants.isEmpty());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
