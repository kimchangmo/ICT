package _01datatype;
/*
* 아스키 코드:1byte로 표현할 수 있는 문자
* (영문자 와 숫자)
* 십진수로 정의한 값을 아스키 코드라 함.
* 예]A의 아스키 코드값:65(이진수 : 1000001)
*
*   키보드에서 A라고 치면 컴퓨터 메모리에
*   1000001로 저장됨.
*   소문자 a는 아스키 코드값이 97
*
* 유니코드:1BYTE로 표현이 안되는 문자
* (한글이나 한자등)
* 은 2BYTE가 필요하다.\\u16진수로 정의한 값을
* 유니코드라 한다.
*
* 가:44032 ->16진수로->AC00
*
*/
public class CharNBoolean {
  public static void main(String[] args) {
    //char형(기본 자료형):하나의 문자를 저장할 수 있는 자료형(2byte),
    //0부터 ~2^16-1까지 저장.
    //값 저장시 하나의 문자를 ‘’(single quotation)으로 감싼다.
    //“”(double quotation)으로 감싸면 무조건 String형(참조형)

    //char ch1 = "가"; // "가" 는 String형(참조형)
    //char ch1 = 'car';
    char ch1 = '가';
    char ch2 = 'A';
    int num1 = 2;
    System.out.println(ch2 + num1); //65(A의 아스키 코드값) + 2 = 67
    //char ch3 = ch2 + num1;
    int num2 = ch2 + num1;
    System.out.println("num2 = " + num2);

    char ch3 = (char)(ch2 + num1);
    System.out.println("ch3 = " + ch3);
    System.out.println("num2를 캐릭터형으로 변환 = " + (char)num2);
    //※아스키(혹은 유니) 코드값(십진수)을 char형으로 형변환 하면
    // 해당 아스키(혹은 유니)코드값에 일치하는 문자로 바꾼다.
    // 반대로 어떤 문자를 int형으로 형변환하면 그 문자의
    // 코드값(아스키 혹은 유니코드)을 알 수 있다
    System.out.println("가 라는 문자를 코드값으로 변환 = " + (int)('가'));
    System.out.println("코드값 44032 를 문자로 변환 = " + (char)(44032));
    System.out.println("");

    char ch4 = '1';
    char ch4_1 = 49; //십진수(코드값)
    //위의 두 변수에는 같은 데이터(문자)가 저장됨
    System.out.println("ch4 = " + ch4 + "\nch4_1 = " + ch4_1);
    System.out.println("");


    //규칙2]char형에 값(데이타) 저장
    //  1.‘’으로 감싸서 하나의 문자를 저장하거나
    //  2.십진수 혹은 16진수로 저장하거나
    //  3.\\u16진수 형태의 값을 저장 할수 있다.
    //  십진수로 저장시 그 숫자는 아스키 코드 혹은 유니코드값이 된다.
    char ch5 = '가';
    char ch5_1 = 44032; //십진수(코드값)
    char ch5_2 = 0xAC00;
    char ch5_3 = '\uAC00'; //이스케이프 문자

    System.out.println("ch5 = " + ch5 + "\nch5_1 = " + ch5_1 + "\nch5_2 = " + ch5_2 + "\nch5_3 = " + ch5_3);
    System.out.println("");

    boolean b1 = true;
    boolean b2 = false;

    //산술연산 x
    //System.out.println(b1 + b2);
    //비교연산 x
    //System.out.println(b1 > b2);
    //논리연산 o
    System.out.println("b1 && b2 = " + (b1 && b2));

    boolean b3 = '가' > 44000;
    System.out.println("b3 = " + b3);
  }/////////main
}//////////class
