package _09wrapperclass;
//[AutoBoxing <-> AutoUnBoxing]
/*
	- 오토박싱, 오토 언박싱은 JDK5.0 이상에서만 적용 됨
	- Wrapper클래스와 기본 자료형과의 관계에서 나온 개념
	- 오토박싱 : 기본 자료형이 자동으로(Auto) 참조형(Wrapper클래스)으로 바뀌는것
	             예] int -> Integer
	- 오토 언박싱 : 참조형(Wrapper클래스)이
	                기본 자료형으로 자동으로 바뀌는거
				          예] Integer -> int
*/
public class WrapperClass01 {
  public static void main(String[] args) {
    int num1 = 200;

    //int -> Integer 이므로 오토박싱.
    Integer num1Obj = num1;
    System.out.println("num1Obj = " + num1Obj);

    //Integer -> int 이므로 오토언박싱(곧 사라질 방법 - deprecated)
    int num2 = new Integer(200);

    //Integer -> int 이므로 오토언박싱
    int num3 = Integer.valueOf(200);

    num3 = num1Obj.intValue(); //오토 언박싱 아니다(int -> int)

    /*
		Wrapper클래스를 사용하는 이점:
		Wrapper클래스 안의 많은 메소드 사용 가능
		예를들면 쉽게 정수를 이진수로 혹은 8진수로 쉽게
		변환 가능 등등
		*/
    System.out.println("byteValue()로 int -> byte : " + num1Obj.byteValue());
    System.out.println("형변환으로 int-> byte : " + (byte)num1);
    System.out.println("200 -> 2진수 : " + Integer.toBinaryString(num1));
    System.out.println("200 -> 16진수 : " + Integer.toHexString(num1));

    /*
		자바의 모든 클래스들은 Object라는 최상위 클래스로 부터
		상속을 받는다.
		Wrapper클래스들은 Object부터 상속받은
		toString()메소드를
		오버라이딩하여 인스턴스 변수 출력시
		주소가 아니라
		실제 저장된 값이 반환되도록 오버라이딩 되었다.
		*/
    System.out.println("num1Obj : " + num1Obj);
    System.out.println("num1Obj.toString() : " + num1Obj.toString());
    /*
		원래 Object클래스의 toString()메소드는
		객체의 메모리 주소를
		아래와 같은 문자열로 반환하는 메소드이다
		패키지명1.패키지명2....클래스명@16진수체계의 메모리 주소
		*/
    WrapperClass01 wc = new WrapperClass01();
    System.out.println(wc);
    System.out.println(wc.toString());
    //10진수를 16진수로
    System.out.println(wc.hashCode());
    System.out.println(wc.getClass().getName() + '@' + Integer.toHexString(wc.hashCode()));
  }///main
}///class
