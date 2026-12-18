package _03controlstatement;

import java.io.IOException;

//<<분기문(조건문)>>
//프로그램 흐름상 분기하고자 할때 사용하는 제어문
//if문/switch문 두 가지가 있다.
//if문 기본 형식 1]
/*
 조건식은 비교식내지 논리식이어야 한다.
 즉 결과값이 true 아니면 false가 나오는 식이거나
 직접 boolean값(true,false)을 줄 수 있다.

 if(조건식 혹은 변수)//만약(if) 조건식이 참이라면
 {//if블락 시작
    조건식이 참일때 실행할 명령문;

 }//if블락 끝

 조건식이 참일때 실행할 명령문이 하나이면
 {}생략가능하다
 {}는 실행문들을 하나로 묶는 블락역할을 한다.
*/
public class IFStatement01 {
  public static void main(String[] args) throws IOException {
    int num1 = 10;

    //조건식이나 변수값이 boolean값이 아닌 식은 조건식으로 불가
    //식은 비교식이나 눈리식만, 변수는 boolean타입만 가능
    if ((num1 % 2) == 0) {
      System.out.printf("%d 은 짝수%n", num1);
    }
    if ((num1 % 2) != 0) {
      System.out.printf("%d 은 홀수%n", num1);
    }
    if (!(num1 % 2 == 0)) {
      System.out.printf("%d 은 홀수%n", num1);
    }
    if ((num1 % 2) != 0) {
      System.out.printf("num1은 %d이다.%n", num1);
      System.out.printf("%d는 홀수이다.",num1);
    }

    /*
		<<System.in.read()메소드>>
		사용자 입력을 받을때까지 블락상태가 된다.
		즉 다음 코드가 실행이 안된다.
		입력한 문자의 아스키 코드값 반환.
		*/
    System.out.println("1.하나의 문자(영문이나 숫자 혹은 특수문자)를 입력하세요.");
    int code = System.in.read(); //사용자의 입력 받는 메소드(한 번 호출할 때마다 딱 1바이트(영문·숫자 기준 한 글자)만 읽어옵니다.)

    System.out.println("사용자가 입력한 값(아스키 코드) : " + code);
    System.out.println("사용자가 입력한 값(문자) : " + (char)code);

    boolean isNumber = code >= '0' && code <= '9';

    if (isNumber) {
      System.out.println("입력한 문자는 숫자다");
    }
    if (!isNumber) {
      System.out.println("입력한 문자는 숫자가 아니다");
    }
    System.out.println();

    /*
		문제]사용자가 입력한 문자가 알파벳이거나 숫자이면
		 “알파벳 혹은 숫자“라고 출력하고
		 아니면 “기타“라고 출력 하여라.
		 (아스키 코드값 모른다고 가정)
		 else문 불가
		 참고로 영문 알파벳의 아스키 코드값은
		 대문자 A(65)~Z(90) ,소문자 a(97) ~z(122)
		*/
    isNumber = (code >= '0') && (code <= '9');
    boolean smallLetter = (code >= 'a') && (code <= 'z');
    boolean capitalLetter = (code >= 'A') && (code <= 'Z');

    if (isNumber || capitalLetter || smallLetter) {
      System.out.println("입력한 문자는 알파벳 혹은 숫자다");
    }
    if (!(isNumber || capitalLetter || smallLetter)) {
      System.out.println("기타");
    }
    System.out.println();

    /*
    <<IDE도구마다 내부적으로 사용하는 줄바꿈(Enter) 차이>>
    이클립스 (Windows 환경 기본값)
    윈도우 전통 방식인 CRLF(\r\n)를 줄바꿈으로 사용
    A + Enter를 누르면 A(65), \r(13), \n(10) 총 3개의 문자가 버퍼에 들어간다
    인텔리제이 (IntelliJ IDEA)
    현대적인 표준인 LF(\n)를 기본 줄바꿈으로 처리
    A + Enter를 누르면 A(65), \n(10) 총 2개의 문자만 버퍼에 들어간다

    즉,이클립스 콘솔은 Enter = 13 + 10 (2글자 분량),인텔리제이 콘솔은 Enter = 10 (1글자 분량)
    */
    System.in.read(); //엔터값 버리기
    System.out.println("2.다시 문자 하나를 입력하세요.");
    char character = (char)System.in.read();
    //System.out.println("character = " + character);

    /*
		문]사용자가 입력한 값이 숫자인지 먼저 판단하고
		숫자라면 2의 배수인지를 판단하여
		2의 배수인 경우만 “2의 배수입니다“라고 출력하여라.
		2의 배수가 아닌 경우 “2의 배수가 아니다“라고 출력
		문자 ‘0’의 아스키 코드값:48,‘1’:49 ‘2’:50......
		*/
    isNumber = (character >= '0') && (character <= '9');
    if (isNumber) {
      if (character % 2 == 0) {
        System.out.println("2의 배수입니다");
      }
      if (character % 2 != 0) {
        System.out.println("2의 배수가 아닙니다.");
      }
    }
  }///main
}///class
