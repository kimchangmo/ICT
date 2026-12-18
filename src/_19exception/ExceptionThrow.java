package _19exception;

/*
예외 객체 생성 후  throw키워드를 이용해서 직접 던지기

• 반환타입 메소드명() throws 예외클래스와 쌍이다..
• throws를 이용해서 던진 예외는 언젠가는 반드시try~catch를 해야 한다.
  즉, 만약 계속 던졌다면최종 main에서는 다시 던질 수는 있지만실행시 에러 고로 try~catch해야 한다.

형식]
접근지정자 [modifier] 반환타입 메소드명 throws 예외클래스 {
  일반적으로 특정조건일때
  throw new Exception();

  //throw 이후의 명령문은 실행이 안된다.
}
*/
public class ExceptionThrow {

  //[인자로 받은 숫자가 짝수면 예외를 던지는 메소드]
  static void throwException(int value) throws Exception {
    if (value % 2 == 0) {
      //예외 객체 생성
      Exception e = new Exception("짝수는 안되요");
      throw e;
    }
    System.out.println(value + "는 홀수");
  }

  public static void main(String[] args) /*throws Exception*/ {
    //내가 던진 예외도 main에서는 반드시 try~catch하자
    //throwException(1004);
    try {
      //throwException(1004);
      throwException(1005);
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }///main
}///class
