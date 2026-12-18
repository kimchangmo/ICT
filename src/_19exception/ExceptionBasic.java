package _19exception;

public class ExceptionBasic {
  public static void main(String[] args) /*throws IOException*/ {
    /*
		1]컴파일 에러(Checked Exception):
			- 컴파일시 발생하는 에러(javac.exe)
			- Syntax에러(문법 오류), IOException(예외 클래스), SQLException(예외클래스)등
			- 컴파일이 안되면 실행이 안됨.
			- 컴파일 에러(외부 자원 사용시 발생하는 컴파일 에러 : IOException, SQLException) 는
			  던지거나(throws)
			  직접 처리(try~catch절) 할 수 있다
			  단, Syntax오류(문법오류)는 직접 수정해야 함
		*/

    //1-1] Syntax에러
    //Int num; //[x] 소문자 i로 수정해야함
    int num; //[o]

    if(true) {}; //해결책 : ; 를 지우거나 else블락을 지운다
    //if(true) {}
    //else {} //[x] else는 항상 if 와 짝을 이루어야 한다.

    //1-2] 외부 자원 사용시 발생하는 컴파일 에러
    /*
    ※자바에서는 외부에 있는 자원을 사용하고자 할때는
    무조건 예외를 발생시킨다.(컴파일 에러의 한 종류)
    read()는 IOException을 던진다.
    read()메소드를 호출한 쪽에서는
    예외를 다시 던지거나 try~catch절로 직접
    예외를 처리해야 한다.
    */

    //해결책 1 : 예외 던지기
    //호출한 메소드() throws 예외클래스{}
    //System.in.read();

    //해결책 2 : try~catch 절로 직접 예외 처리하기
    //try{} catch(예외클래스 변수){}
    /*
    try {
      System.in.read();
    } catch (IOException e) {
      throw new RuntimeException(e);
    }
    */

    /*
		2] 런타임 에러(UnChecked Exception)
		- 컴파일시에는 체크가 안됨.실행시에만 발생되는 에러
		- RuntimeException계열(
		   NullPointerException,ArithmeticException,
		   ArrayIndexOutOfBoundsException등)
		- main메소드에서는 throws해도 오류 발생. 즉, 직접 처리(try~catch절)해야만 한다

		  ※예외 발생시 JVM은 해당 예외클래스를 인스턴스화 해서
		   예외 객체를 프로그램쪽에 전달한다.
		*/

    //2-1] ArrayIndexOutOfBoundsException:배열의 크기를 벗어난 인덱스 사용시
    //try~catch블락 미사용 : 예외 발생 코드부터 코드진행 멈추고 프로그램 종료
    //try~catch블락 사용 : 예외 발생 코드부터 코드진행 멈추고 바로 catch블락이 실행되고
    //                     catch블락 이후의 코드는 계속 실행된다
    try {
      int[] array = new int[2];
      array[0] = 100;
      System.out.println(array[0]);
      array[1] = 200;
      System.out.println(array[1]);
      array[2] = 300;
      System.out.println(array[2]);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("관리자에게 문의(010-1234-5678)");
    }

    //2-2] NullPointerException :
    //인스턴스 변수에 해당 객체의 메모리 주소가
    //저장이 안된 경우에 .으로 객체의 멤버에 접근할때 발생
    String nullString = null;
    try {
      System.out.println(nullString.toUpperCase());
    } catch (NullPointerException e) {
      System.out.println("주소가 없는(null) 변수로는 포인트(참조) 할수 없어요.");
    }

    //2-3] ArithmeticException : 0으로 나눌때 발생
    try {
      System.out.println(1004/0);
    } catch (ArithmeticException e) {
      //[예외 메세지 출력방법]

      // 1. 사용자 임의 예외 메시지
      //System.out.println("0으로 나눌수 없어요");

      //2. 예외 클래스의 인스턴스 변수 이용 : e.toString()
      // "예외클래스 : 예외메시지" 형태를 문자열로 반환
      //System.err.println(e);

      //3. e.getMessage() : 예외 메시지만 출력
      //System.err.println(e.getMessage());

      //4. e.printStackTrace() : 개발할때 주로 사용
      e.printStackTrace();
    }

  }///main
}///class
