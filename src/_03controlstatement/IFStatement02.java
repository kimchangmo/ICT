package _03controlstatement;

import java.io.IOException;

/*
* if문 기본형식2]
* if(조건식){
* 	조건식이 참일때 실행할 명령문;
* }
* else{
* 	조건식이 거짓일때 실행할 명령문;
* }		 *
* 역시 실행할 명령문이 하나일때는
* {} 생략 가능
* 경우의 수가 2가지 일때 주로 사용한다
*/
public class IFStatement02 {
  public static void main(String[] args) throws IOException {
    int num1 = 1004;

    System.out.println("[if문 첫번째 형식으로 짝/홀수 판단]");
    if (num1 % 2 == 0) {
      System.out.println("짝수\n");
    }
    if (num1 % 2 != 0) {
      System.out.println("홀수\n");
    }

    System.out.println("[if문 두번째 형식으로 짝/홀수 판단]");
    if (num1 % 2 == 0) {
      System.out.println("짝수\n");
    } else {
      System.out.println("홀수\n");
    }

    /*
		 -삼항 연산자
		 if ~else문과 같다.
		 코드를 짧게 표현할때 주로 사용(if ~else문 대신에)
		 또한 메소드의 인자로도 전달할수 있다(if~else 는 불가)
		 구문]
		 변수 = 조건식 ? 참일때 값 : 거짓일때 값 ;
		*/
    System.out.println("[삼항 연산자로 짝/홀수 판단]");
    String result = (num1 % 2 == 0) ? "짝수" : "홀수";

    System.out.println(result);
    System.out.println((num1 % 2 == 0) ? "짝수\n" : "홀수\n"); //메소드(println)의 인자로 if~else사용

    //<<삼항연산자 안에 삼항연산자 사용>>
    System.out.println("[짝/홀수 판단 후 짝수인경우 \"100이상\"인지 판단]");
    if (num1 % 2 == 0) {
      System.out.printf("%d 는 짝수이면서", num1);
      if (num1 >= 100) {
        System.out.printf(" 100 이상이다.\n", num1);
      } else {
        System.out.printf(" 100 미만이다.\n", num1);
      }
    } else {
      System.out.println("홀수\n");
    }

    System.out.println("\n[짝/홀수 판단 후 짝수인경우 \"100이상\"인지 판단 - 이중삼항 연산자]");
    System.out.println(num1 % 2 == 0 ? num1 >= 100 ? "짝수면서 100이상" : "짝수면서 100미만" : "홀수");
    System.out.println();

    System.out.println("1.하나의 문자를 입력");
    int ascii = System.in.read();

    //문제]한 문자를 입력받아 숫자인지 아닌지
    //if ~else문 과 삼항 연산자를 이용하여 판단하여라.
    boolean isNumber = ascii > '0' && ascii < '9';

    System.out.println("[if ~ else 버전]");
    if (isNumber) {
      System.out.printf("%c 은(는) 숫자다.\n", (char)ascii);
    } else {
      System.out.printf("%c 은(는) 숫자가 아니다.\n", (char)ascii);
    }

    System.out.println("[삼항 연산자 버전]");
    System.out.println(isNumber ? (char)ascii + " 은(는) 숫자다." : (char)ascii + " 은(는) 숫자가 아니다.");
    System.out.println();
    System.in.read(); //엔터값(\n) 버리기

    /*
		문]숫자 인지 판단 후 2의 배수를 판단하고
		 2의 배수면 “2의 배수” 출력,
		 아니면 “2의배수가 아님“출력
		 또한 숫자가 아니고
		 알파벳이라면 대소문자를 판단한후
		 대문자인 경우 “대문자” 출력,
		 소문자인 경우 “소문자“출력
		 if~else문 사용
		 가정]숫자나 알파벳만 입력한다고 가정하자.
		*/
    System.out.println("2.다시 하나의 문자를 입력");
    char word = (char)System.in.read();
    isNumber = (word >= '0') && (word <= '9');
    boolean smallLetter = (word >= 'a') && (word <= 'z');
    boolean capitalLetter = (word >= 'A') && (word <= 'Z');

    System.out.println("[if ~ else 버전]");
    if (isNumber) {
      System.out.printf("%c 은(는) ", word);
      if (word % 2 == 0) {
        System.out.printf("2의배수 다.\n");
      } else {
        System.out.printf("2의배수가 아니다.\n");
      }
    } else {
      if (smallLetter) {
        System.out.printf("%c 은(는) ", word);
        System.out.printf("소문자 다.\n");
      } else if (capitalLetter) {
        System.out.printf("대문자 다.\n");
      } else {
        System.out.printf("숫자나 알파벳이 아니다.\n");
      }
    }

    System.out.println("[삼항 연산자 버전]");
    System.out.println(isNumber ? (word % 2 == 0) ? "2의배수" : "2의배수가 아니다" : smallLetter ? "소문자" : "대문자");
  }///main
}///class
