package _01datatype;
/*
	<<String형(참조형)>>
	기본 자료형이 아니다
	문자열을 저장할 수 있는 데이타 타입.
	자바에서 문자열을 나타낼때는 “”(double quotation)감싼다.
	+는 숫자 연산에 사용될때는 더하기를 의미한다
	문자열에 사용될때는 문자열 연결을 의미한다.
	문자열 + 숫자 는 문자열이 됨
*/
public class StringType {
  public static void main(String[] args) {
    //참조형과 기본 자료형 사이에 형변환(Type Casting)이 안된다.
    int num = 4;
    //String strnum = num; //X
    //String strnum = (String)num; //X
    //int num_ = (int)"1004"; //X
    String alpha = "A";
    System.out.println(alpha + num); //"A" + 4 = "A4"
    System.out.println('A' + 4); //'A' + 4 = 69
    System.out.println((char)('A' + 4));

    //1) new 연산자를 사용해서 문자열 저장
    String stringWithNew = new String("new 연산자 사용");
    System.out.println("stringWithNew = " + stringWithNew);
    //2) 기본 자료형처럼 문자열 저장
    String stringLikeBasic = "기본 자료형처럼 문자열 저장";
    System.out.println("stringLikeBasic = " + stringLikeBasic);
    //3) +가 문자열에 사용될때는 문자열연결 을 의미
    String plus = stringWithNew + ", " + stringLikeBasic;
    System.out.println("plus = " + plus);

    int kor = 100, eng = 100, math = 100;
    System.out.println("총점 : " + kor + eng + math);
    System.out.println("총점 : " + (kor + eng + math));

    //문자열 생성 : JDK 15에서 텍스트 블락 등장 : """ """
    //텍스트 블락 안에서는 ""(더블 쿼테이션)이 일반 문자열로 처리됨.
    String name = "가길동";
    int age = 20;
    String address = "종로";

    System.out.println("[텍스트 블락 미사용]");
    //줄바꿈 하기 : \r\n 필수
    String stringNoUse = "안녕하세요.\r\n\"텍스트블락\" \"미사용 버전\"입니다.\r\n좀불편하네요.\n";
    System.out.println(stringNoUse);
    stringNoUse = "안녕\r\n" + "텍스트블락 미사용\r\n" + "귀찮네.\n";
    System.out.println(stringNoUse);

    //변수 사용
    //문자열과 변수를 + 로 연결해야 함
    String profileNoUse =
        "내 이름은 " + name + "입니다.\r\n" +
        "나이는 " + age + "살 입니다.\r\n" +
        "사는 곳은 " + address + "입니다.\n" +
        name + " 소개 였습니다.\n"
        ;
    System.out.println(profileNoUse);

    System.out.println("[텍스트 블락 사용]");
    //줄바꿈 하기 : \r\n 불필요
    String stringUse = """
        안녕하세요.
        "텍스트블락" "사용 버전"입니다.
        안불편하네요.
        """;
    System.out.println(stringUse);

    //변수 사용
    //+ 연결 불필요
    //변환지시자와 메소드 사용해서 문자열에서 특정 부분을 변수의값으로 대체
    String profileUse = """
        내 이름은 %s입니다.
        나이는 %d살 입니다.
        사는 곳은 %s입니다.
        %s 소개 였습니다.
        """
        .formatted(name, age, address, name)
        ;
    System.out.println(profileUse);
    //같은 변수를 여러번 사용시 위치 지정자를 사용해 변수를 한번만 호출하도록 가능.
    //ex)%1$s 를 위치 지정자라 한다.
    //1$의 의미 : 1은 formatted메소드의 인자의 순서(1부터 시작)
    profileUse = """
        내 이름은 %1$s입니다.
        나이는 %2$d살 입니다.
        사는 곳은 %3$s입니다.
        %1$s 소개 였습니다.
        """
        .formatted(name, age, address)
    ;
    System.out.println(profileUse);
  }//////////main
}//////////class
