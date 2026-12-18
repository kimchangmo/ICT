package _10stringclass;

import java.util.Arrays;
import java.util.Scanner;

public class StringMethod {
  public static void main(String[] args) {
    //String클래스의 주요 메소드
    String str1 = "Welcome To Java!"; //16
    String str2 = "안녕 자바!"; //6

    //1]int length() :문자열의 길이 반환.
    System.out.println("[legnth()메소드]");
    System.out.println("str1의 길이 : " + str1.length());
    System.out.println("str2의 길이 : " + str2.length());

    //2]char charAt(int index)
    //:문자열에서  index에 해당하는 하나의 문자를 반환한다.
    // index는 0부터 시작한다.
    System.out.println("[charAt()메소드]");
    System.out.println("str1의 5번째 문자 : " + str1.charAt(4));
    System.out.println("str2의 5번째 문자 : " + str2.charAt(4));
    //각 인덱스 위치에 해당하는 문자들 출력
    //자바는 문자열을 바로 인덱싱 할수 없다. 그래서 charAt(인덱스) 사용
    for (int i = 0; i < str2.length(); i++) {
      System.out.printf("%s인덱스에 해당하는 문자 : %s%n", i, str2.charAt(i));
    }
    String jumin = "012345-1234567";
    System.out.println(jumin.charAt(7) == '1' ? "남자" : "여자");
    //3]int codePointAt(int index) :
    //문자열에서 index에 해당하는 아스키(유니코드) 코드값 반환
    System.out.println("[codePointAt()메소드]");
    System.out.println("str1의 4번째 문자 : " + str1.codePointAt(3));
    System.out.println("str2의 4번째 문자 : " + str2.codePointAt(2));

    //4]int compareTo(String anotherString)
    // 두 문자열을 비교하는 데 첫번째 문자부터
    // 순차적으로 비교해 나간다
    // 첫번째 문자열의 코드값이 크면 양수
    // 첫번째 문자열의 코드값이 작으면 음수
    // 첫번째 와 두번째 문자열이 모두 같으면 0을 반환한다.
    // ※두 문자열의 비교시에는 주로 equals()메소드 사용
    // compareTo()메소드는 정렬할때 사용(오버라이딩한 메소드안에서)
    System.out.println("[compareTo()메소드]");
    System.out.println("ABc".compareTo("ABC"));
    System.out.println("ABC".compareTo("ABc"));

    System.out.println("ABC".compareTo("ABC") == 0 ? "문자열이 같다" : "문자열이 다르다");
    // =
    System.out.println("ABC".equals("ABC") ? "문자열이 같다" : "문자열이 다르다");

    System.out.println("ABCD".compareTo("A")); //남은 문자 갯수 반환
    System.out.println("A".compareTo("ABCD"));

    //5] String concat(String str)  :두 문자열을 연결할때
    //                               +와 같은 기능
    System.out.println("[concat()메소드]");
    System.out.println("JAVA".concat(" WORLD").concat(" HI!"));

    //6]boolean contains(CharSequence s):
    //문자열에 특정 문자열이 포함되었지는
    //판단하는 메소드. 특정 문자열이 포함 되었으면
    //true 아니면 false반환.
    System.out.println("[contains()메소드]");
    System.out.println(str1. contains("To"));
    System.out.println(str1. contains("to"));
    String email = "ictman@naver.com";
    System.out.println(email. contains("@") ? "이메일 형식이다" : "이메일 형식이 아니다");

    //7]static String copyValueOf(char[] data)
    // static String copyValueOf(char[] data, int offset, int count)
    // static String valueOf(char[] data)
    // static String valueOf(char[] data, int offset, int count)
    // char형 배열 -> 하나의 문자열로 변환
    // 또한 기본 자료형을 문자열로 변환시에도 사용할 수 있다
    // 예:true =>"true",100=>"100",3.14=>"3.14"변환시 등
    System.out.println("[ValueOf()메소드]");
    //1. char[] -> String
    char[] chArr = {'A', 'C', 'A', 'D', 'E', 'M', 'Y'};
    System.out.println(String.valueOf(chArr));
    System.out.println(String.valueOf(chArr, 3, 3)); //"DEM"
    //2. 기본자료형 -> String
    System.out.println(String.valueOf(true)); //"true"
    // =
    System.out.println(Boolean.toString(true)); //"true"

    System.out.println(String.valueOf(3.14)); //"3.14"
    // =
    System.out.println(Double.toString(3.14)); //"3.14"

    //8]char[] toCharArray() : 문자열을 char형 배열로 반환
    //String -> char[].valueOf 의 반대
    chArr = "가나다라".toCharArray();
    System.out.println(Arrays.toString(chArr));

    //9]boolean endsWith(String suffix)
    //:문자열이 특정 문자열로 끝나면 true ,
    // 아니면 false
    System.out.println("[endsWith()메소드]");
    System.out.println("www.nate.com".endsWith("com"));
    System.out.println("www.nate.com".endsWith(".kr"));

    //10]boolean startsWith(String prefix)
    //   boolean startsWith(String prefix,int offset)
    //:문자열이 특정 문자열로 시작하면 true,아니면 false
    System.out.println("[startsWith()메소드]");
    System.out.println("www.nate.com".startsWith("www"));
    System.out.println("www.nate.com".startsWith("195.168"));
    System.out.println("www.nate.com".startsWith("nate", 4));

    //11]static String format(String format, Object... args)
    //:출력 형식을 지정하여 문자열로 반환할때
    System.out.println("[format()메소드]");
    System.out.println(String.format("국어 : %s 영어 : %s 수학 : %s 평균 : %.2f", 90, 91, 92, (90+91+92)/3.0));

    //12]byte[] getBytes() :
    //String ->byte[] 변환
    //배열로 반환 될때 아스키 코드값으로 변환 됨.
    //* 한글은 getBytes()로 적용하지 말자.
    System.out.println("[getBytes()메소드]");
    byte[] by = "ABCD".getBytes();
    System.out.println(Arrays.toString(by));

    //13]int indexOf(String str):문자열에서 특정 문자열의
    //   시작 인덱스를 반환,특정 문자열이 없는 경우 -1 반환
    System.out.println("[indexOf()메소드]");
    System.out.println("JAVA".indexOf("AVA"));
    System.out.println("JAVA".indexOf("A"));
    System.out.println("JAVA".indexOf("VA"));
    System.out.println("JAVA".indexOf("aVA")); // -1 즉, 대상문자열 없음
    System.out.println("JAVA".indexOf("VA", 3)); //3은 대상문자열을 찾는 시작 인덱스

    //14]int lastIndexOf(String str) : 문자열에서 특정 문자열의
    // 시작 인덱스를 반환하는데 뒤에서 부터 찾는다
    // 특정 문자열이 없는 경우 -1반환.
    System.out.println("[lastindexOf()메소드]");
    System.out.println("JAVA".lastIndexOf("AVA"));
    System.out.println("JAVA".lastIndexOf("JA"));
    System.out.println("JAVA".lastIndexOf("VA", 3)); //3은 대상문자열을 찾는 시작 인덱스(뒤에서부터 0,1,2...)

    //15]문자열에서 특정 문자열 일부 혹은 한 문자를 다른 문자열이나 다른 문자로
    //   대체한 문자열 반환
    //String replace(char oldChar, char newChar)
    //String replace(CharSequence target, CharSequence replacement)
    System.out.println("[replace()메소드]");
    String str3 = str1.replace('T', 'G');
    System.out.println("str3 = " + str3);
    //※String에 저장된 더에터는 절대 불변(Immutable)
    System.out.println("str1(원본) = " + str1);
    System.out.println(str1.replace('o', 'a'));
    System.out.println(str1.replace("Java", "Korea"));

    //replaceAll은 정규표현식 형태의 문자열도 지정 가능
    //replace은 정규표현식 형태의 문자열 지정 불가능
    String password = "Ab1가2Cd34";
    //<비밀번호를 문자열 갯수만큼 *로 표시하기(한글만 제외)>
    //"Ab1가2Cd34" -> "*** 가 *****"

    //1.replace() 사용시 - 정규표현식 사용 불가
    String star = "";
    for (int i = 0; i < password.length(); i++) {
      if (!(password.charAt(i) >= '가' && password.charAt(i) <= '힣')) {
        star += '*';
      } else {
        star += password.charAt(i);
      }
    }
    System.out.println("암호화된 비밀번호 : " + star);
    //2.replaceAll() 사용시 - 정규표현식 사용
    System.out.println("암호화된 비밀번호 : " + password.replaceAll("[a-zA-Z1-9]", "*"));

    //16]String[] split(String regex) :
    //문자열을 특정 구분자(혹은 정규표현식에 맞는 패턴)로 분리해서 String형 배열로 반환.
    //해당 구분자가 없는 경우 배열 크기가 1인 String형 배열이
    //생성되면서 모든 문자열이 0번방에 저장됨
    System.out.println("[split()메소드]");
    //<구분자가 확실한 문자열 : 구분자로 split한다>
    String tel = "010-1234-5678";
    String[] strArr = tel.split("-"); //구분자로 문자열 쪼개기
    for (int i = 0; i < strArr.length; i++) {
      System.out.println(String.format("strArr[%s] : %s", i, strArr[i]));
    }

    String today = "2026.12.10";
    //.(dot)은 정규표현식의 패턴 문자다
    //.은 패턴문자가 아닌 하나의 '.' 문자로 표현하기위해 \\를 붙인다.
    strArr = today.split("\\.");
    System.out.println(Arrays.toString(strArr));

    //<구분자는 없지만 패턴은 존재하는 문자열- 정규표현식 사용>
    //숫자를 구분자로 알파벳만 분리하자
    String regex = "AB4CDE5F12XYZ";
    strArr = regex.split("[0-9]+");
    System.out.println(Arrays.toString(strArr));

    //17]String substring(int beginIndex)
    //: 문자열에서 시작 인덱스부터 문자열 끝까지를 추출하는 메소드
    System.out.println("[substring()메소드]");
    System.out.println("Welcome".substring(3));

    String filename = "my.portfolio.ppt";
    int beginIndex = filename.lastIndexOf(".") + 1;
    System.out.println("확장자 : " + filename.substring(beginIndex));

    //18]String substring(int beginIndex, int endIndex)
    //시작인덱스부터 끝 인덱스-1 까지 문자열 추출
    //끝인덱스는 포함 안됨.
    System.out.println("ict@nate.com".substring(4, 8));

    //문]@와 .사이의 문자열을 추출하여 출력하여라(for문 사용)
    String[] emails= {"a@b.c","kim@nate.com","choi@cyworld.com","park@naver.com"};
    for (int i= 0; i < emails. length; i++) {
      //beginIndex=emails[i].indexOf("@")+1;
      //int endIndex = emails[i].lastIndexOf(".");
      //System.out.println(emails[i].substring(beginIndex,endIndex));
      System.out.println(emails[i].split("@")[1].split("\\.")[0]);
    }

    //19]String toLowerCase() : 대문자를 소문자로 변환
    //20]String toUpperCase() : 소문자를 대문자로
    System.out.println("[toLowerCase()/toUpperCase() 메소드]");
    System.out.println("대문자 : " + str1.toUpperCase());
    System.out.println("소문자 : " + str1.toLowerCase());

    //대소문자 구분없이 아이디 체크하기
    //회원의 아이디가 소문자 "park" 라고 가정.
    Scanner sc = new Scanner(System.in);
    System.out.println("아이디 입력");
    String username = sc.nextLine();

    //1] equalsIgnoreCase 사용
    System.out.println("park".equalsIgnoreCase(username) ? "회원" : "비회원 혹은 아이디 오류");
    //2] toLowerCase() 나 toUpperCase() 사용
    System.out.println("park".equals(username.toLowerCase()) ? "회원" : "비회원 혹은 아이디 오류");

    //21]String trim() : 양쪽 끝에 있는 공백 제거
    //문자열은 값을 비교하기전에 항상 trim()해라
    //※항상 문자열 비교시에는 트림후 비교하여라
    System.out.println("Before trim : X" + "      JA    V    A     " + "Y");
    System.out.println("After trim : X" + "      JA    V    A     ".trim() + "Y");

    //22]boolean matches(String regex):문자열이 정규표현식 패턴에 일치하면  true,
    //   아니면 false
    email = "kimmo4649@gmail.com";
    System.out.println(email.matches("[a-z0-9]+@[a-z]+\\.[a-z]{3,}") ? "이메일 형식" : "이메일 형식아님");

  }///main
}///class
