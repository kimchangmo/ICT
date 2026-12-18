package _03controlstatement;

import java.io.IOException;
import java.util.Scanner;

/*
	 정수식(산술식): 연산의 결과값이 int거나 변수의 타입이 정수인
	                 byte/short/char/int/
	                 혹은
	                 String/Enum타입이 올수 있다.
	                 단, long형은 해당 안됨.

	 예] num % 5(산술식) 혹은 num(변수)

	 switch(정수식 혹은 변수){
	 	case 값1 :
	 	명령문1;
	 	....
	 break;
	 case 값2 :
	 	명령문2;
	 break;
	 ......
	 case 값n :
	 	명령문n;
	 break;

	 [default :
	 	명령문m;
	 	[break;]
	 ]
	 }

	 범위를 가지고 분기할때는 일반적으로 if문을 사용하고
	 정수식의 결과값이나 변수의 값이 이산적일때 switch문 사용.
	 break문을 만나면 switch문 밖으로 빠져 나옴.
*/
public class SwitchStatement {
  //Switch Expression(스위치 표현식) 반환
  static String getWeekend(String day) {
    //리턴에 쓰는건 스위치 표현식만 가능
    return switch (day) {
      case null ->
        "요일이 전달되지 않았습니다.";
      case "월", "화", "수", "목" ->
        "주중입니다.";
      case "토", "일" ->
        "주말입니다.";
      default ->
        "불금입니다.";
    };
  }

  //Enhanced Switch(향상된 스위치문)
  static String getGradeDetail(Integer score) {
    return switch (score) {
      //case 참조형타입(ex Integer) 변수 when 변수로 범위 지정 가능
      case Integer s when s < 0 || s > 100 ->
        "0 ~ 100 사이의 점수를 입력하세요.";
      case Integer s when s >= 90 -> {
        String remark = (s >= 95) ? " (최우수)" : "";
        //블락 안에서 반환할때는 반드시 yield
        yield "A학점" + remark;
      }
      case Integer s when s >= 80 ->
        "B학점";
      case Integer s when s >= 70 ->
        "C학점";
      case Integer s when s >= 60 ->
        "D학점";
      default -> {
       int needed = 60 - score;
       yield "F학점 (D학점까지 " + needed + "점 부족)";
      }
    };
  }

  public static void main(String[] args) throws IOException {
    Scanner sc = new Scanner(System.in);
    System.out.println("숫자 입력");
    int inputNum = sc.nextInt();
    System.out.println("입력한 숫자 = " + inputNum);
    System.out.println();

    int remain = inputNum % 3;
    System.out.println("[if문으로 나머지 판단]");
    if (remain == 0) {
      System.out.println("나머지는 0");
    } else if (remain == 1) {
      System.out.println("나머지는 1");
    } else {
      System.out.println("나머지는 2");
    }
    System.out.println();

    System.out.println("[switch문으로 나머지 판단]");
    switch (remain) {
      case 0 :
        System.out.println("나머지는 0");
        break;
      case 1 :
        System.out.println("나머지는 1");
        break;
      default :
        System.out.println("나머지는 2");
        //break;
    }

    //switch (inputNum % 2 == 0) {} //boolean(비교식) 사용불가 식은 산술식이어야 한다.
    //switch (inputNum % 2 == 0 || inputNum >= 0) {} //논리식 사용불가
    //변수는 정수 타입 byte/short/int/char/String/ENUM 타입만 가능
    byte b = 1;
    switch (b){} //O
    char ch = 'A';
    switch (ch){} //O
    String s = "스위치문";
    switch (s){} //O
    long ln = 1004; //정수타입이지만 불가
    //switch (ln){} //X

    //여러 case를 동시에 처리
    //case 값1 :
    //case 값2 :
    //case 값3 :
    //............
    //case 값n : 명령어; break;
    //값1, 값2, ...값n인 모든경우에 명령어가 실행된다
    String day = "화";

    switch (day) {
      case "토" :
      case "일" :
        System.out.println("주말입니다.");
        break;
      case "월" :
      case "화" :
      case "수" :
      case "목" :
        System.out.println("주중입니다.");
        break;
      default:
        System.out.println("불금입니다.");
    }



    System.out.println();
    //스위치문에 char타입 사용
    System.out.println("첫번째 숫자");
    int fnum = sc.nextInt();

    System.out.println("연산자(+, -, *, /)");
    char op = (char)System.in.read();

    System.out.println("두번째 숫자");
    int snum = sc.nextInt();
    switch (op) {
      case '+' :
        System.out.printf("%d + %d = %d %n", fnum, snum, fnum + snum);
        break;
      case '-' :
        System.out.printf("%d - %d = %d %n", fnum, snum, fnum - snum);
        break;
      case '*' :
        System.out.printf("%d * %d = %d %n", fnum, snum, fnum * snum);
        break;
      case '/' :
        System.out.printf("%d / %d = %d %n", fnum, snum, fnum / snum);
        break;
      default :
        System.out.println("잘못된 연산자 기호입니다.");
    }

    System.out.println();
    System.out.println("국어 점수");
    int kor = sc.nextInt();
    System.out.println("영어 점수");
    int eng = sc.nextInt();
    System.out.println("수학 점수");
    int math = sc.nextInt();

    /*
		문]평균을 구해서 90점이상 “A학점“출력
		80점이상 “B학점“출력
		70점이상 “C학점“출력
		60점이상 “D학점“출력
		60점미만 “F학점“을 출력하여라
		단,switch문 사용
		*/

    int avg = (kor + eng + math) / 3;
    avg = avg / 10; //뒤에 한자리수 빼기

    switch (avg) {
      case 10 :
      case 9 :
        System.out.println("A학점");
        break;
      case 8 :
        System.out.println("B학점");
        break;
      case 7 :
        System.out.println("C학점");
        break;
      case 6 :
        System.out.println("D학점");
        break;
      default :
        System.out.println("F학점");
    }
    System.out.println();
    /*
      <<Switch Expression(스위치 표현식) : JDK14 혹은 Enhanced Switch(향상된 스위치) : JDK 21>>
      - 화살표 와 yield를 사용해 switch자체가 하나의 값(Expression)을 반환할수 있다.
      - 기존 switch문은 값을 반환하지 않는 실행문(Statement)이다.
      - case String s, when 가드 조건, case null등 타입검사(Enhanced Switch)
    */

    //Switch Expression(스위치 표현식)
    //기존 switch문은 break;를 빼먹으면 아래 case까지 실행됨.
    //->(화살표)를 쓰면 해당 case만 실행되고 break 필요없이 자동으로 끝난다.
    //쉼표(,)로 여러 case를 묶을수도 있다.
    //Switch가 표현식 즉, 식이기때문에 메소드에서 반환도 가능하다.
    //메소드에서 값 반환시는 반드시 default키워드 필수
    switch (avg) {
      case 10, 9 ->
        System.out.println("A학점");
      case 8 ->
        System.out.println("B학점");
      case 7 ->
        System.out.println("C학점");
      case 6 ->
        System.out.println("D학점");
      default ->
        System.out.println("F학점");
    }

    System.out.println( getWeekend(null));
    System.out.println( getWeekend("수"));
    System.out.println( getWeekend("금"));

    System.out.println(getGradeDetail(97));
    System.out.println(getGradeDetail(50));
  }///main
}///class
