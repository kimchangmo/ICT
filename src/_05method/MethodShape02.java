package _05method;

import java.io.IOException;
import java.util.Scanner;

/*
	메소드 형식 2:매개변수는 없고 반환 값이 있는 경우
	※ 메소드 형식2 은 주로 메소드안에서 데이터를 생성(예:사용자로부터 값을 입력받기)하여
	 그 값으로 처리한 후 그 결과값을 반환하고자 할때
	 주로 사용
	접근지정자 [modifier] 반환자료형(반환타입) 메소드명(){

		 처리할 일;
		 return 결과값;

	}
	결과값을 메소드를 호출한 쪽에 반환 할때는
	return이라는 키워드 사용
	*/
public class MethodShape02 {
  //메소드 정의
  private static int noParamYesReturn() {
    int sum = 0;
    for (int i = 1; i <= 10; i++) {
      sum += i;
    }

    return sum;
  }
  // 사용자로 부터 국영수 점수를 입력받아 평균을 구해서 학점을
  // 반환하는 메소드 정의
  // 예] "A학점","B학점"...
  static String getGrade() {
    Scanner sc = new Scanner(System.in);
    //과목 메시지
    String subjects[] = {"국어", "영어", "수학"};
    //총합 저장용
    int total = 0;

    for (int i = 0; i < subjects.length; i++) {
      System.out.printf("%s 점수 입력%n", subjects[i]);
      total += sc.nextInt();
    }
    //Switch Expression 표현식은 반환 가능
    return switch(total / (subjects.length * 10)) {
      case 10,9 -> "A 학점";
      case 8 -> "B 학점";
      case 7 -> "C 학점";
      case 6 -> "D 학점";
      default -> "F 학점";
    };
  }

  /*[문]
	 메소드 안에서 사용자로부터 숫자 두개(Scanner)와
	 산술 연산자(System.in.read()사용)를 입력받는 (+,-,*,/)
	 메소드로
	 산술 결과는 메소드 안에서 바로 출력하고
	 산술 연산자 기호를 반환하는 메소드를 정의 해라.
	 그리고 main메소드에서 호출하여
	 사용자가 입력한 연산자를 출력하여라.
	*/
  static char getOperations() throws IOException {
    Scanner sc = new Scanner(System.in);
    char sign;
    int num1, num2;

    System.out.println("숫자1 입력");
    num1 = sc.nextInt();
    System.out.println("산술기호 입력");
    sign = (char)System.in.read();
    System.out.println("숫자2 입력");
    num2 = sc.nextInt();

    switch (sign) {
      case '+' -> System.out.printf("%s + %s = %s%n", num1, num2, num1 + num2);
      case '-' -> System.out.printf("%s - %s = %s%n", num1, num2, num1 - num2);
      case '*' -> System.out.printf("%s * %s = %s%n", num1, num2, num1 * num2);
      case '/' -> {
        if (num2 == 0) {
          System.out.println("0으로 나눌수 없습니다.");
        } else {
          System.out.printf("%s / %s = %.2f%n", num1, num2, (double)num1 / (double)num2);
        }
      }
      default -> System.out.println("틀린 연산자");
    }
    return sign;
  }

  public static void main(String[] args) throws IOException {
    //2]메소드 호출
    int value = noParamYesReturn();
    System.out.println("1부터 10까지 누적합 : " + value);
    System.out.println("1부터 10까지 누적합 : " + noParamYesReturn());

    //System.out.println("당신의 학점은 " + getGrade());
    System.out.println("사용자가 입력한 연산자는 " + getOperations());
  }///main
}///class
