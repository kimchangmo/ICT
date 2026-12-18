package _04array;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayType01 {
  public static void main(String[] args) {
    /*
		배열:하나의 이름(배열명)으로 같은 자료형의 데이타를
		     여러개 저장할 수 있는 메모리
		     (메모리가 연속적으로 생김).참조형이다.
    */

    //1차원(선형) 배열]

    /*
		 arrayNum이라는 배열명으로
		 “int형의 배열“을 선언하는것
		 arrNum이라는 이름으로 Stack영역에
		 주소를 저장할 수 있는 메모리가 생김
		*/

    //2]메모리 할당- 실제 값(데이타)을 저장할 수 있는 메모리를
    //               heap영역에 생성하기 위해 new연산자 사용.
    /* int[5]에서 5는 배열크기 즉 메모리의 갯수다
		 * new연산자:실제 데이타를 저장할 메모리를
		             heap영역에 새롭게 생성하라는 의미
		 */
    int[] arrayNum;
    arrayNum = new int[5];

    //3]배열 값 할당
		/*
		배열은 초기화를 하지 않아도
		해당 자료형의 기본값으로 초기화 된다.
		예] int :0,double:0.0 boolean:false,char:' ’(빈값),참조형:null등
		*/
    System.out.println("[값 할당 전]");
    for (int i = 0; i < 5; i++) {
      System.out.printf("arrayNum[%s] : %s%n", i, arrayNum[i]);
    }

    //배열 초기화
    System.out.println("[값 할당 후]");
    arrayNum[0] = 10;
    arrayNum[1] = 20;
    arrayNum[2] = 30;
    arrayNum[3] = 40;
    arrayNum[4] = 50;
    for (int i = 0; i < 5; i++) {
      System.out.printf("arrayNum[%s] : %s%n", i, arrayNum[i]);
    }
    System.out.println("배열의 크기 : " + arrayNum.length);
    //4]배열 크기 사용해서 출력
    for (int i = 0; i < 5; i++) {
      if (i != arrayNum.length-1) {
        System.out.printf("arrayNum[%s] : %s, ", i, arrayNum[i]);
      } else {
        System.out.printf("arrayNum[%s] : %s%n", i, arrayNum[i]);
      }
    }
    
    //배열 선언과 동시에 메모리 할당(권장)
    String strArray[] = new String[3];
    System.out.println("strArray = " + strArray);
    System.out.println("[값 할당 전]");
    for (int i = 0; i < strArray.length; i++) {
      System.out.printf("strArray[%s] : %s%n", i, strArray[i]);
    }

    //배열 선언과 동시에 초기화
    //첫번째 방법 : {} 배열 초기화자만 사용
    //double dbArr[] = {1.1111, 2.2222, 3.3333};

    //두번째 방법 : new 자료형[]{} - 배열 크기 미지정
    double dbArr[] = new double[] {1.1111, 2.2222, 3.3333};
    for (int i = 0; i < dbArr.length; i++) {
      System.out.printf("dbArr[%s] : %s%n", i, dbArr[i]);
    }

    //boolean blArr[];
    //blArr = {true, 3 > 2, false}; //배열 선언 후 초기화자로 초기화 불가
    boolean blArr[] = {true, 3 > 2, 3 > 2 && 5 < 3, false};
    for (int i = 0; i < blArr.length; i++) {
      System.out.printf("blArr[%s] : %s%n", i, blArr[i]);
    }

    /*
		 Scanner클래스의 메소드 정리]
			----------------------------------------
			 | 개행(\r\n) | 읽는 데이타
			-----------------------------------------
			nextInt() | 읽지 않는다 | 숫자만 읽은다 (12)
			-----------------------------------------
			next() | 읽지 않는다 | 구분자(공백,탭,개행)를 기준으로 한 토큰씩 읽는다
			-----------------------------------------
			nextLine()| 읽은후 버린다 | 한 라인 전체를 읽는다(마지막 개행까지 읽는다)
			-----------------------------------------
			예)
			1004+엔터
			nextInt():1004 반환.개행은 버퍼에 남아 있다
			next():“1004”반환.개행은 버퍼에 남아 있다
			nextLine():“1004"반환.읽은 개행은 버린다

			next()와 nextLine() 차이
			Hello World +엔터
			next():“Hello”반환.“World”를 읽으려면 next()한번 더 호출한다
			nextLine():한 줄 전체를 읽은 후 개행을 버린다.즉 “Hello World”반환
		 */
    Scanner sc = new Scanner(System.in);
    System.out.println("숫자를 입력 하세요");
    int answer = sc.nextInt();
    System.out.println("answer = " + answer);
    System.out.println("이름을 입력하세요");
    sc.nextLine(); //\n을 읽어서 버린다.
    String name = sc.nextLine();
    System.out.println("name = " + name);

    //[학생 수만큼 입력 받기]
    System.out.println("학생수를 입력하세요");
    int countOfStudent = sc.nextInt();
    System.out.println("학생수 : " + countOfStudent);
    String names[] = new String[countOfStudent];
    //학생 수만큼 반복해서 입력받음
    for (int i = 0; i < names.length; i++) {
      System.out.printf("%s번째 학생 이름 : ", i+1);
      names[i] = sc.next();
    }

    //출력
    for (int i = 0; i < countOfStudent; i++) {
      System.out.printf("%s번째 학생 이름 : %s%n", i, names[i]);
    }

    //문1]int형 배열 jumsu에 저장된 점수의 총합과 평균을 구해라 그리고 출력하여라.
    int[] jumsu = {98,99,180,34,10900,67,990,1004,19,5004,189,55,66,78,890,990,2000};
    int sum = 0;
    int maxNum = 0;

    for (int i = 0; i < jumsu.length; i++) {
      sum += jumsu[i];
    }
    System.out.println("총합 : " + sum + " / 평균 : " + (double)sum / jumsu.length);

    //문2]상기 jumsu배열에 저장된 값 중 최대값을 구하여라.
    for (int i = 0; i < jumsu.length; i++) {
      if (jumsu[i] > maxNum) {
        maxNum = jumsu[i];
      }
    }
    System.out.println("최대값 : " + maxNum);

    //문3]일차원 배열을 크기 순서대로 재 배치후 출력하자.(내림차순)
    for (int i = 0; i < jumsu.length-1; i++) {
      for (int j = i+1; j < jumsu.length; j++) {
        if (jumsu[i] < jumsu[j]) {
          int temp = jumsu[j];
          jumsu[j] = jumsu[i];
          jumsu[i] = temp;
        }
      }
    }
    System.out.println("크기별 재배치 : " + Arrays.toString(jumsu));
  }///main
}///class
