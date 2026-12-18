package _09wrapperclass;

import common.Utils;

import java.util.Scanner;

public class WrapperClass03 {

  private static boolean isNumber(String value) {
    //방법 1]
    //for (int i = 0; i < value.length(); i++) {
    //  int codepoint = Character.codePointAt(value, i);
    //  if (!(codepoint >= '0' && codepoint <= '9')) {
    //    return false;
    //  }
    //}

    //방법 2]
    for (int i = 0; i < value.length(); i++) {
      if (!Character.isDigit(Character.codePointAt(value, i))) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    char ch = 'A';
    Character chObj = ch; //오토박싱
    ch = chObj; //오토언박싱
    ch = chObj.charValue(); //오토언박싱이 아님.

    /*
		[Character클래스의 주요 메소드]
		1]static int codePointAt(CharSequence seq,int index)
		  static int codePointAt(char[] a,int index)
		  static int codePointAt(char[] a,int index,int limit)
		  :문자열에서 index에 해당하는 위치의 한 문자의
		  아스키 코드(유니코드)값을 반환한다.(index는 0부터 시작)
		*/
    System.out.println("[codePointAt 메소드]");
    System.out.println(Character.codePointAt("ABCD", 2)); //2번째위치의 코드(유니코드)값 반환
    System.out.println(Character.codePointAt("AB가D", 2)); //2번째위치의 코드(유니코드)값 반환
    char[] chArr = {'a', 'b', '가', 'd'};
    System.out.println(Character.codePointAt(chArr, 2)); //2번째 배열 인덱스의 코드(유니코드)값 반환
    System.out.println(Character.codePointAt(chArr, 1, 3)); //limit = index개수 제한.

    //2]static boolean isDigit(char ch)
    //  static boolean isDigit(int codePoint)
    //  :어느 한 문자가 숫자인지 아닌지 판단하는 메소드.]
    System.out.println("[isDigit 메소드]");
    System.out.println(Character.isDigit('A')); //false
    System.out.println(Character.isDigit('9')); //true
    System.out.println(Character.isDigit('9') ? "숫자다" : "숫자가 아니다");
    System.out.println(Character.isDigit('가') ? "숫자다" : "숫자가 아니다");

    System.out.println("[내가만든 isNumber() 메소드]");
    System.out.println(Utils.isNumber("1004")); //Utils클래스 사용(기능은 동일)
    System.out.println(isNumber("100사"));
    System.out.println(isNumber("10A432"));

    //3]static boolean isLetter(char ch)
    //static boolean isLetter(int codePoint)
    //:문자인지 아닌지(언어(한글,한문,영어,일본어등)에 해당하는 것만(숫자 문자는 제외))
    // 판단하는 메소드
    System.out.println("[isLetter 메소드]");
    System.out.println(Character.isLetter('가')); //true
    System.out.println(Character.isLetter('家')); //true
    System.out.println(Character.isLetter('G')); //true
    System.out.println(Character.isLetter('9')); //false
    System.out.println(Character.isLetter('#')); //false

    //4]static boolean isWhitespace(char ch)
    //  static boolean isWhitespace(int codePoint)
    //:공백 문자인지 판단하는 메소드
    System.out.println("[isWhitespace 메소드]");
    System.out.println(Character.isWhitespace('가'));
    System.out.println(Character.isWhitespace(' '));
    System.out.println(Character.isWhitespace(32)); //공백 코드값

    String whiteSpace = "   Q  W E    R  ";
    //문자열에 포함된 공백 수
    int whiteCount = 0;
    for (int i = 0; i < whiteSpace.length(); i++) {
      if (Character.isWhitespace(Character.codePointAt(whiteSpace, i))) {
        whiteCount++;
      }
    }
    System.out.println("공백 수 : " + whiteCount);

    //5]대소문자를 판단하는 메소드(영문자에만 적용)
    //static boolean isLowerCase(char ch)
    //static boolean isUpperCase(char ch)
    //알파벳이 아닌 문자에 적용시 모두 false반환.
    System.out.println("[isLowerCase/isUpperCase 메소드]");
    System.out.println(Character.isLowerCase('A'));
    System.out.println(Character.isLowerCase('a'));
    System.out.println(Character.isLowerCase('9'));
    System.out.println(Character.isLowerCase('가'));
    System.out.println(Character.isUpperCase('A'));
    System.out.println(Character.isUpperCase('a'));

    // string -> char[]
    System.out.println("[String클래스의 toCharArray() 메소드]");
    String value = "한국 ICT 인재 개발원";
    chArr = value.toCharArray();
    System.out.println(chArr[0]);

    /*
		  문제]
		  아이디를 입력받는데 알파벳 소문자 와 숫자만 입력 받아야한다
		  그외 문자가 포함되면 “잘못 입력했어요“라고 출력하고
		  정확한 아이디를 입력 받을때까지 계속 입력 받도록 하여라.
		  단,숫자로 시작해서도 안 된다

		  hint]아이디 입력받을때 Scanner의 nextLine사용
		       String클래스의 toCharArray()사용
		*/
    //boolean result = true;
    /*
    boolean result = false; //와일문 안돌아가게 막아놓음(스캐너 입력 귀찮)
    while (result) {
      Scanner sc = new Scanner(System.in);
      System.out.println("아이디를 입력하세요.(알파벳소문자, 숫자)");
      String userid = sc.nextLine();

      for (int i = 0; i < userid.length(); i++) {
        boolean isLower = Character.isLowerCase(Character.codePointAt(userid, i));
        boolean isDigit = Character.isDigit(Character.codePointAt(userid, i));
        int firstChar = Character.codePointAt(userid, 0);

        if (
            !(isLower) && //소문자체크
            !(isDigit) || //숫자체크
            (firstChar >= '0' && firstChar <= '9') //첫글자 숫자인지 체크
        ) {
          System.out.println("잘못 입력했어요.");
          result = true;
          break;
        }
        else {
          result = false;
        }
      }//for
      if (!result) {
        System.out.println("당신의 아이디는 \"" + userid + "\" 입니다.");
      }
    }//while
    */
    //[정규 표현식 사용]
    while(true) {
      Scanner sc = new Scanner(System.in);
      System.out.println("아이디를 입력하세요.(알파벳소문자, 숫자)");
      String userid = sc.nextLine();

      boolean isMatch = userid.matches("[a-z]+[a-z0-9]*");
      if (!isMatch) {
        System.out.println("잘못 입력했어요.");
      } else {
        System.out.println("당신의 아이디는 \"" + userid + "\" 입니다.");
        break;
      }
    }//while

    //6]대문자를 소문자로 , 소문자를 대문자로
    //영어외의 문자 전달시 해당 문자 그대로 반환
    //static char toUpperCase(char ch)
    //static int toUpperCase(int code)
    //static char toLowerCase(char ch)
    //static int toLowerCase(int code)
    System.out.println("[toLowerCase/toUpperCase 메소드]");
    System.out.println(Character.toLowerCase('A'));
    System.out.println(Character.toLowerCase('a'));
    System.out.println(Character.toLowerCase('9'));
    System.out.println(Character.toLowerCase('가'));
    System.out.println(Character.toUpperCase('A'));
    System.out.println(Character.toUpperCase('a'));

    //문]사용자로부터 문자열(영문자)을 입력받아서
    //   대문자는 소문자로,소문자는 대문자로 변경하여
    //   출력하여라
    //   영문자만 입력한다고 가정하자
    //   예]Hello입력 => hELLO출력
    Scanner sc = new Scanner(System.in);
    System.out.println("문자열(영문자)를 입력하세요.");
    String alphabet = sc.nextLine();
    chArr = alphabet.toCharArray();

    //방법1] 바로출력
    //for (int i = 0; i < alphabet.length(); i++) {
    //  if (Character.isLowerCase(chArr[i])) {
    //    System.out.print(Character.toUpperCase(chArr[i]));
    //  }
    //  else if (Character.isUpperCase(chArr[i])) {
    //    System.out.print(Character.toLowerCase(chArr[i]));
    //  }
    //}
    //System.out.println();

    //방법2] 변경해서 방(배열) 에 다시 저장
    //for (int i = 0; i < alphabet.length(); i++) {
    //  if (Character.isLowerCase(chArr[i])) {
    //    chArr[i] = Character.toUpperCase(chArr[i]);
    //  }
    //  else {
    //    chArr[i] = Character.toLowerCase(chArr[i]);
    //  }
    //  System.out.print(chArr[i]);
    //}
    //System.out.println();

    //방법3] 문자들을 하나씩 String형 변수에 누적
    String toConvert = "";
    for (int i = 0; i < alphabet.length(); i++) {
      if (Character.isLowerCase(chArr[i])) {
        toConvert += Character.toUpperCase(chArr[i]);
      }
      else {
        toConvert += Character.toLowerCase(chArr[i]);
      }
    }
    System.out.println(toConvert);

    //문제] 문자열 뒤에서부터 출력
    chArr = toConvert.toCharArray();
    for (int i = chArr.length-1; i >= 0; i--) {
      System.out.print(chArr[i]);
    }

  } ///main
}///class
