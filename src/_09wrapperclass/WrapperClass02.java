package _09wrapperclass;

import java.util.Scanner;

public class WrapperClass02 {
  public static void main(String[] args) {
    /*
    [Integer Wrapper클래스의 주요 메소드]
		1] 십진수인 숫자 형식의 문자열(“1004”)을 숫자(1004:십진수)로 변경
		   static int parseInt(String s);
		   static Integer valueOf(String s);
		   모든 래퍼 클래스의 value0f()는 기본 자료형 -> 해당 래퍼클래스로 변환
		   예 :
		        Integer Integer.valueOf(int)
		        Character Character.valueOf(char)
		        Double Double.valueOf(double)
		*/
    String strNumber = "1000";
    //문자열 이므로 "101000"
    System.out.println(10 + strNumber);
    //parseInt로 정수로 변경하여 1010
    System.out.println("\"1000\"를 숫자 1000으로 변경(parseInt) : " + (10 + Integer.parseInt(strNumber)));
    System.out.println("\"1000\"를 숫자 1000으로 변경(parseInt) : " + (10 + Integer.valueOf(strNumber)));

    Scanner sc = new Scanner(System.in);
    //System.out.println("나이 입력");
    //<nextInt() 로 입력받는 경우>
    //숫자가 아닌 거 입력시 java.util.InputMismatchException에러
    //int age = sc.nextInt();
    //System.out.println("10년 후 나이 : " + (10+age));

    //<nextLine() 로 입력받는 경우>
    //String strAge = sc.nextLine();
    //숫자가 아닌 거 입력시 java.lang.NumberFormatException
    //System.out.println("10년 후 나이 : " + (10 + Integer.parseInt(strAge)));

    //<parseInt 와 value0f>
    //valueOf는 메소드 체인 연결이 가능

    //>>int -> byte 로 변환 하기
    //1.parseInt 사용
    //"1000" -> 1000
    Integer numObj = Integer.parseInt(strNumber); //오토박싱
    //1000 -> -24(바이트)
    System.out.println(numObj.byteValue());

    //2.valueOf 사용 : 메소드 체인
    //"1000" -> 1000 -> -24(바이트)
    System.out.println(Integer.valueOf(strNumber).byteValue());

    String pi = "3.14";
    //Integer.parseInt(pi); //NumberFormatException 정수 형식이 아님
    // 소수점이 포함된 숫자형식의 문자열 -> Double이나 Float사용
    System.out.println(Float.parseFloat(pi));
    System.out.println(Double.parseDouble(pi));

    //1-1] 2진수나 8진수나 16진수 형식의 문자열을 숫자(십진수)로 바꿀때 사용하는 메소드
    //static int parseInt(String s, int radix) //radix = 몇진수인지 결정
    //static Integer valueOf(String s, int radix)
    System.out.println(Integer.parseInt("1010", 2));
    System.out.println(Integer.parseInt("1010", 8));
    System.out.println(Integer.parseInt("1A", 16));

    //2]숫자를 문자열로 변경 :
    //static String toString(int i)
    //static String toString(int,int radix)
    int num2 = 1000;
    //2-1]정적 메소드 사용
    System.out.println(Integer.toString(num2)); //1000 -> "1000"
    System.out.println(Integer.toString(num2, 16)); //1000 -> 16진수형태의 문자열로 변경
    //2-2]인스턴스형 메소드 사용
    Integer intObj = num2; //오토박싱
    System.out.println(intObj.toString()); //1000 -> "1000"
    //위 두 라인을 한줄로
    System.out.println(Integer.valueOf(num2).toString());

    /*3]십진수를 각 진수로 변환
	 	  static String toBinaryString(int i) : 2진수형태의 문자열
	   	static String toOctalString(int i) : 8진수형태의 문자열
	   	static String toHexString(int i) : 16진수형태의 문자열
    */
    System.out.println(Integer.toBinaryString(15));
    System.out.println(Integer.toOctalString(15));
    System.out.println(Integer.toHexString(15));

    //정리]
    //[1]숫자 형식의 문자열을 숫자로 : parse계열 메소드
    //static int parseInt();

    //[2]valueOf()계열
    /*
    static Integer valueOf(int i) :
    int->Integer
    위는 JDK5.0이후 부터는 의미없음.
    오토박싱을 사용하면 되니까(단, 메소드 체인시 유리)
    */

    //[3]숫자를 문자열로: toString()계열
    //static String toString(int);
    //String toString()
    //[1]번과 [3]은 기억

    /*
    [4]모든 Wrapper클래스에는 “valueOf()” 메소드를 가지고 있다

    1.기본 자료형 -> 참조형으로 변환
    static 기본형을 추상화한 클래스 valueOf(기본형)
    Integer.valueof(int) -> Integer
    Character.valueOf(char)->Character
    또한, 오토박싱으로도 참조형으로 변환할 수 있다
    boolean b = true;
    Boolean boolObj=Boolean.valueOf(b); //valueOf()사용
    혹은
    Boolean boolObj = b; //오토박싱 사용

    2. 숫자 형식의 문자열 -> 숫자로 변환
    static Wrapper클래스 valueOf(String):

    주로 parse계열 많이 사용
    Float fObj = Float.valueOf(“3.14");
    float f = Float.parseFloat(“3.14”);
    */

  }///main
}///class
