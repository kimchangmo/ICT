package _10stringclass;

class A{}
class B{}

public class StringBasic {
  public static void main(String[] args) {
    /*
    [값(데이타) 비교]
    기본 자료형에서 == 는 실제 저장된 값 비교하는 비교 연산자.
    참조형에서 == 는 주소 비교(단,같은 클래스 타입끼리만 비교 가능)
    타입이 다른 클래스의 주소 비교시는 object의 equals()메소드 사용
    */

    //기본 자료형 값 비교
    int num1 = 20, num2 = 20;
    String result = num1 == num2 ? "데이터(값)이 같다" : "데이터(값)이 다르다";
    System.out.println("result = " + result);

    //참조 자료형 값 비교
    A a = new A();
    B b = new B();
    System.out.printf("a의 주소 : %s b의 주소 : %s%n", a, b.toString());
    //result = a == b ? "주소가 같다" : "주소가 다르다"; //[x] 타입이 다르면 == 사용불가

    A a_ = new A();
    System.out.printf("a의 주소 : %s a_의 주소 : %s%n", a, a_);
    result = a == a_ ? "주소가 같다" : "주소가 다르다"; //[o] 타입이 같으면 == 사용가능
    System.out.println("result = " + result);

    //a = b; //[x] 타입이 다르면 대입 연산도 불가.
    //a = a_; //[o] 단, 타입이 다르더라도 두 타입간의 상속관계가 있다면 가능.

    //<Object의 equals()메소드>
    //  타입이 다르더라도 주소 비교 가능한 메소드
    //  주소가 같으면 True, 다르면 false반환
    result = a.equals(b) ? "주소가 같다" : "주소가 다르다";
    System.out.println("result = " + result);

    //<new 연산자 사용해서 String객체 생성>
    String str1 = new String("JAVA");
    String str2 = new String("JAVA");

    System.out.println("[new 연산자 사용]");
    System.out.println(str1 == str2); //false
    System.out.println(str1.equals(str2)); //true
    /*
    ※String클래스에서 실제 저장된 문자열 비교시에는
    equals()메소드 사용하자 (==는 사용하면 안된다.왜냐하면 주소비교한다)

    String클래스에서 Object클래스의 equals()메소드를
    주소값 비교가 아니라 실제 저장된 문자열값을
    비교하도록 오버라이딩 해놓음
    */
    //<기본 자료형처럼 new없이 바로 문자열 대입해서 String객체 생성>
    String str3 = "Hello";
    String str4 = "Hello";
    System.out.println("[new 연산자 미사용]");
    System.out.println(str3 == str4); //true(주소가 같다는 의미)
    System.out.println(str3.equals(str4)); //true
    System.out.println("Hello".equals("HeLLo")); //false (대소문자 구분해서 비교)
    System.out.println("Hello".equalsIgnoreCase("HeLLo")); //true (대소문자 구분 X)

    /*
		역시 Wrapper클래스처럼 String클래스에서도
		Object클래스의 toString()메소드를
		메모리 주소가 아닌 "실제 저장된 문자열을 반환" 하도록 오버라이딩 해 놓음
		*/
    System.out.println(str1);

  }///main
}///class
