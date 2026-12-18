package _01datatype;

public class JungSuType {
  public static void main(String[] args) {
    /*
		<<원칙>>
		1.큰 자료형과 작은 자료형의 연산 결과는 큰 자료형을 따른다.
		2.같은 자료형끼리의 연산 결과는 같은 자료형이 된다
	  <예외>
	  int형보다 작은 자료형(byte,short,char)들끼리
	  연산 결과는 int형이다.즉,적용이 안된다.
		*/
    //규칙1) 기분 자료형중 수치형에서도 정수형의 대표 자료형은 int
    byte b1;
    b1 = 127;
    System.out.println("b1 = " + b1);
    b1 = (byte)128; //강제적 형변환
    System.out.println("데이터 손실 b1 = " + b1);
    //규칙2]int형보다 작은 자료형(byte,short,char)들의
    //연산 결과는 int형이다.(예외에 속하는 것)
    byte b2 = 20, b3 = 30;
//    byte b4 = b2 + b3;
//    int b4 = b2 + b3;
    byte b4 = (byte)(b2 + b3);
    System.out.println("b4 = " + b4);
    /*
		규칙3]정수형에서 int형보다 작은 자료형들을 제외한
		자료형들끼리(int,long)의 연산 결과는 모두 원칙을 따른다.
		즉,
		즉 int형 과 int형 의 연산결과는 int형
		long형과 long의 연산결과는 long형
		int형과 long형의 연산결과는 long형
		*/
    int num1;
    int num2 = 100, num3 = 200;
    long ln1 = 1000, ln2 = 2000;
    num1 = num2 + num3;
    System.out.println("num1 = " + num1);
    long ln3 = ln1 + ln2;
    System.out.println("ln3 = " + ln3);
    num1 = (int)(ln1 + num2);
    num1 = (int)ln1 + num2;
    /*컴파일러에게 22억이라는 숫자는 int형 상수가 아닌
    long형 상수라는 것을 알려주기위해 숫자 뒤에 l이나 L을 붙인다.*/
    long ln4 = 22000000000000L;
    System.out.println("ln4 = " + ln4);
    //규칙4)숫자 앞에 0이 붙으면 8진수를 의미한다.
    num1 = 0412; // (4 * 8^2) + (1 * 8^1) + (2 * 8^0)
    System.out.println("num1 = " + num1);
    //규칙5]숫자 앞에 0x(0X)가 붙으면 16진수를 의미
    //0,1,2...9,A(10을 의미),B,C,D,E,F(15를 의미)
    num1 = 0x10a; // (1 * 16^2) + (0 * 16^1) + (10 * 16^0)
    System.out.println("num1 = " + num1);
    System.out.println("");


    //1]국어, 영어, 수학 점수 및 점수 총합을 저장할 수 있는
    //변수 4개를 선언하여라(int형 사용)
    int korean, english, math, gradesum;
    //2]국어에는 89,영어는 99,수학은 78을 저장하여라
    korean = 89;
    english = 99;
    math = 78;
    //3]국영수의 총합을 구해서 1]번에서 선언한 총합 저장용 변수에 저장하여라.
    gradesum = korean + english + math;
    //4]각 국영수 점수 및 총합을 출력하여라
    System.out.println("국어 = " + korean + "\n영어 = " + english + "\n수학 = " + math + "\n점수총합 = " + gradesum);
  }////////////main
}//////////class
