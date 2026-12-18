package _19exception;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/*
finally절 : 예외가 발생하든 안하든 반드시 실행 하고자 하는
            명령문들을 기술.

1) try ~catch절
  - 예외 직접 처리
2) try ~catch~finally절
	- 예외 직접 처리후 반드시 실행할 문장도 처리
3) try ~finally절
	- 예외는 던지고(throws) 예외가 발생하든 안하든  반드시 실행할 문장 처리

※ finally절안에 있는 명령문은
   return문을 만나더라도 실행됨,
   단,System.exit(0)를 만나면 당연히 실행안됨.

   [1.외부 자원 사용시 발생하는 예외 클래스들(컴파일 예외) 처리 방법]
   1-1. 직접 처리하지 말고 던지자
        해당 메소드명 옆에 throws 예외클래스명
   1-2. 예외를 개발자가 직접 처리 try~catch절 이용

      try {
              예외가 발생할 만한 코드
      }
      catch(예외클래스 인스턴스변수) {

            예외발생시 catch절에서 처리
      }

	※try는 단독으로 못쓰고
    	try~catch 혹은
    	try~finally절 혹은
    	try~catch~finally의 쌍으로 사용한다.
  ※런타임 예외는 던져봤자 의미 없다.
   반드시 try~catch절로 직접 처리해야 한다
  ※main메소드에서는 런타임 예외는 반드시 try~catch
   컴파일 예외는 던지거나 try~catch해도 됨.
*/
public class ExceptionFinally {
  //[컴파일 예외 발생하는 메소드]
  static void compile() throws IOException {
    System.out.println("한 문자 입력 :");
    int code = System.in.read();
    System.out.println("입력 문자 : " + (char) code);
  }

  static void tryFinally() throws IOException {
    try {
      compile();
    } finally {
      System.out.println("반드시 실행할 명령문");
    }
  }

  //[런타임 예외 발생하는 메소드]
  static void runTime() {
    Integer.parseInt("백억원");
  }

  static void tryCatchFinally() {
    Scanner sc = new Scanner(System.in);
    int age = -10;
    try {
      System.out.println("나이 입력 :");
      age = sc.nextInt();
      //return; //[테스트시 숫자 입력] finally절이 실행됨
      System.exit(0); //[테스트시 숫자 입력] finally절이 실행안됨(바로종료)
    } catch (InputMismatchException e) {
      //예외발생시 처리 코드
      System.out.println("나이는 숫자만...");
    } finally {
      //예외가 발생하든 안하든 무조건 실행되는 코드
      System.out.println("당신의 10년후 나이 : " + (age + 10));
    }
  }

  public static void main(String[] args) /*throws IOException*/ /*throws NumberFormatException*/ {
    //1. 컴파일 예외는 main에서는 던지거나 try~catch 한다
    //tryFinally();
    try {
      tryFinally();
    } catch (Exception e) {
      e.printStackTrace();
    }

    //2. 런타임 예외는 main에서는 던지면 실행오류 발생.
    //고로 반드시 try~catch
    try {
      runTime();
    } catch (Exception e) {
      System.out.println("숫자 형식이 아니야");
    }
    tryCatchFinally();

  }///main
}/// class
