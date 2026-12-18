package _05method;
/*
	메소드(method):객체에서 행동(기능)을 의미
	프로그래밍 관점에서 보면 (데이타를 가지고)어떤 일을
	처리하는 하나의 부품
	※메소드는 class 블락안에서 정의 해야하고
	 메소드안에서는 메소드를 정의 할 수 없다
	※메소드 정의시 반드시 반환타입(자료형)이 있어야 한다.
	※메소드명은 변수 명명규칙처럼 만들면 된다.
	 소문자로 시작한다(동사형).
	 의미있는 이름으로 지어라

	※메소드는 중복 코딩 제거의 장점이 있다

	[메소드 정의]

	접근지정자(Access Modifier) [Modifier] 반환타입 메소드명([매개변수들]){

		처리할 일;
		[return 결과값;]
	}

	[메소드 형식 1]
	:매개변수도 없고 반환값도 없는 경우
	결과값을 반환하지 않을때 반환 타입은 void
	※주로 [출력하는 기능]을 담당한다.

	접근지정자 [modifier] void 메소드명(){

		처리할 일;

	}
*/
public class MethodShape01 {
  //1]메소드 선언
  static void noParamNoReturn1() {
    System.out.println("===========메인 메뉴========");
    System.out.println("1.New   2.Continue   3.Exit");
    System.out.println("============================");
  }

  static void noParamNoReturn2() {
    int returnValue = 99;
    //return returnValue; //void라서 값 반환 불가

    //System.out.println("return문 이전");
    //return;
    //System.out.println("return문 이후"); //Unreachable statement

    if (returnValue % 2 == 0) {
      System.out.println(returnValue + "는 짝수");
      return;
    }
    System.out.println(returnValue + "는 홀수");
  }

  public static void main(String[] args) {
    System.out.println("프로그램 시작");
    //2]메소드 호출
    noParamNoReturn1();
    noParamNoReturn2();
    System.out.println("프로그램 종료");
  }///main
}///class
