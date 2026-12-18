package _03controlstatement;

import java.io.IOException;
import java.util.Scanner;

/*
	 if문 기본형식3]
	 if(조건식1){
	 	조건식1이 참일때 실행할 명령문1
	 }
	 else if(조건식2){
	 	조건식2이 참일때 실행할 명령문2
	 }
	 else if(조건식3){
	 	조건식3이 참일때 실행할 명령문3
	 }
	 else if(조건식4){
	 	조건식4이 참일때 실행할 명령문4
	 }
	 ..........
	 ...............
	 else if(조건식 n) {
	 	조건식n이 참일때 실행할 명령문n
	 }
	 [
		 else {
		 	모든 조건식이 거짓일때 실행할 명령문 else
		 }
	 ]
   3가지이상으로 분기시 사용. 즉, 경우의 수가 3가지 이상일때 사용
*/
public class IFStatement03 {
  public static void main(String[] args) throws IOException {
    int kor = 99, eng = 80, math = 89;
    double avg = (kor + eng + math) / 3.0;

    if (avg >= 90) {
      System.out.println("A학점");
    } else if (avg >= 80) {
      System.out.println("B학점");
    } else if (avg >= 70) {
      System.out.println("C학점");
    } else if (avg >= 60) {
      System.out.println("D학점");
    } else {
      System.out.println("F학점");
    }
    System.out.println();

    /*
		문]숫자인지 판단후 2의 배수를 판단하고
		2의 배수면 “2의 배수” 출력,아니면 “2의배수가 아님“출력
		또한 숫자가 아니고
		알파벳이라면 대소문자를 판단한후
		대문자인경우 “대문자” 출력, 소문자인 경우 “소문자“출력
		단,if ~else if()만 이용
		*/
    System.out.println("하나의 문자 입력");
    char word = (char)System.in.read();
    System.in.read(); //엔터값 버리기
    boolean isNumber = (word >= '0') && (word <= '9');
    boolean smallLetter = (word >= 'a') && (word <= 'z');
    boolean capitalLetter = (word >= 'A') && (word <= 'Z');
    int split = 2;

    if (isNumber && (word % split) == 0) {
      System.out.printf("%c 은(는) %d 의배수 다.\n", word, split);
    } else if (isNumber && (word % split) != 0) {
      System.out.printf("%c 은(는) %d 의배수가 아니다.\n", word, split);
    } else if (smallLetter) {
      System.out.printf("%c 은(는) 소문자 다.\n", word);
    } else if (capitalLetter) {
      System.out.printf("%c 은(는) 대문자 다.\n", word);
    } else {
      System.out.printf("%c 은(는) 숫자나 알파벳이 아니다.(기타)\n", word);
    }

    //스캐너 사용
    Scanner sc = new Scanner(System.in);
    System.out.println("첫번째 숫자 입력 하시오.");
    int num1 = sc.nextInt();
    System.out.println("두번째 숫자 입력 하시오.");
    int num2 = sc.nextInt();
    System.out.println("세번째 숫자 입력 하시오.");
    int num3 = sc.nextInt();
    System.out.printf("num1 : %s, num2 : %s, num3 : %s %n", num1, num2, num3);

    //문](종합)세 숫자 중 최대 값을 구하는 로직을 작성하자
    //if문 형식 3가지 중 아무거나 사용 가능
    if (num1 > num2 && num1 > num3) {
      System.out.println("num1 이 최대값.");
    } else if (num2 > num1 && num2 > num3) {
      System.out.println("num2 가 최대값.");
    } else if (num3 > num1 && num3 > num2) {
      System.out.println("num3 가 최대값.");
    } else if (num1 == num2 || num1 == num3 || num2 == num3) {
      System.out.println("동일한 값이 존재.");
    }
  }///main
}///class
