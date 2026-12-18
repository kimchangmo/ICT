package _01datatype;

import java.math.BigDecimal;

public class SilSuType {
  public static void main(String[] args) {
    //※실수형에서 대표 자료형은 double이다.
    //규칙1]정수형과 실수형을 연산시 연산 결과는 실수형이다.
    //실수형이 정수형보다 큰 그릇이라고 생각하자
    //long(정수형):8byte,float(실수형):4byte
    long ln = 100;
    float f1 = 200;
//    long ln1 = ln + f1;
//    var ln1 = ln + f1;
    float ln1 = ln + f1;
    System.out.println("ln1 = " + ln1);
    long ln2 = (long)(ln + f1);
    System.out.println("ln2 = " + ln2);
    System.out.println("");
    


    float kor = 99, eng = 80, math = 96;


    float avg = (kor + eng + math) / 3;
    System.out.println("avg(float) = " + avg);

    double avg1 = (kor + eng + math) / 3;
    System.out.println("avg1(double) = " + avg1);
    System.out.println("avg1(소수점제거) = " + (int)avg1);

    /*
		규칙2]실수형에서 기본 데이타 타입은 double이다
		소수점이 붙으면 무조건 double형으로 처리
		단, 소수점이 붙지 않은 값은 float에 담을 수 있다.*/
//    float f3 = 3.14;
    //방법1) 실수 숫자뒤에 f 나 F
    float f3 = 3.14F;
    System.out.println("f3 = " + f3);
    //방법2) 형변환
    f3 = (float)3.14;
    System.out.println("f3 = " + f3);
    System.out.println("");
    //규칙3]실수형도 같은 자료형끼리의 연산 결과는 같은 자료형,
    //큰 자료형과 작은 자료형과의 연산결과는 큰 자료형.
    float ff1 = 100, ff2 = 3.14F, fresult;
    double d1 = 100, d2 = 3.14, dresult;

    fresult = ff1 + ff2;
    System.out.println("fresult = " + fresult);
    dresult = d1 + d2;
    System.out.println("dresult = " + dresult);
    dresult = ff1 + d2;
    System.out.println("dresult = " + dresult);
    System.out.println("");

    /*
    반지름이 10인 원의 면적을 구해라
    단,면적을 저장하는 변수의 타입을 3가지 형태(int/float/double)의
    자료형에 저장하여 출력하여라 그리고 소수점을 제거하여라
    원의 면적:반지름 * 반지름 * 3.14
    단,아래의 변수 radius 와 pi를 사용해서 구해라
    */
    int radius = 10;
    double pi = 3.14;
    int areaOfCircleInt;
    float areaOfCircleFloat;
    double areaOfCircleDouble;

    areaOfCircleInt = (int)(radius * radius * pi);
    areaOfCircleFloat = (float)(radius * radius * pi);
    areaOfCircleDouble = radius * radius * pi;

    System.out.println("int형 원의 면적 : " + areaOfCircleInt);
    System.out.println("float형 원의 면적(소수점 제거) : " + (int)areaOfCircleFloat);
    System.out.println("double형 원의 면적(소수점 제거) : " + (int)areaOfCircleDouble);
    System.out.println("");

    //부동 소수점
    //정수 와 정수,정수 와 실수 연산은 정상
    //실수와 실수 연산시 일부에서 Floating Point Error에러 발생
    //부동 소수점으로 표현하기 어려운 실수들 즉,0.1,0.2등을 연산시 발생
    d1 = 0.1;
    d2 = 0.2;
    System.out.println(d1 + d2);
    System.out.println(d1 + d2 == 0.3);
    System.out.println(d1 * d2);

    BigDecimal big1 = new BigDecimal("0.1");
    BigDecimal big2 = new BigDecimal("0.2");
    BigDecimal big3 = big1.add(big2);
    System.out.println("big3 = " + big3);
    System.out.println(big3.compareTo(new BigDecimal("0.3")) == 0);
  }////////////main
}/////////////class
