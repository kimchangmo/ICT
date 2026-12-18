package _10stringclass;
/*
	 	<StringBuffer 클래스>
		String클래스(immutable)는 기존 문자열로 새로운 문자열로 변형하면
		기존 문자열은 변하지 않고
		새롭게 변형된 문자열을 저장하기 위해서 메모리가 새롭게 생성된다.

		이런 메모리 낭비를 막기위해서 StringBuffer(StringBuilder)클래스가 사용된다.
		즉, StringBuffer클래스는 기존 문자열이 변한다(mutable)
		(메모리가 계속 생기지 않고)
*/
public class StringBufferClass {
  public static void main(String[] args) {
    //[StringBuffer클래스의 주요 메소드]
    //StringBuffer buf = "HELLO"; //[x]직접 대입 불가
    //StringBuffer를 생성 하면서 초기화 하지 않기
    StringBuffer buf = new StringBuffer();
    System.out.println("buf : " + buf); //빈문자열 저장
    System.out.println("buf.toString() : " + buf.toString());
    System.out.println("저장된 문자열의 길이 : " + buf.length());
    System.out.println("기본 버퍼 크기 : " + buf.capacity()); //16(단위는 글자수:16자)

    //String에 빈문자열 저장
    String str = new String("");
    System.out.println("str : " + str);
    System.out.println("str.toString() : " + str.toString());
    System.out.println("저장된 문자열의 길이 : " + str.length());

    //1]StringBuffer append():기존 문자열뒤에 문자열 추가
    System.out.println("[append() 메소드]");
    buf.append("JAVA");
    System.out.println(">>JAVA저장 후");
    System.out.println("buf : " + buf); //원본문자열이 변경된다.
    System.out.println("buf.toString() : " + buf.toString());
    System.out.println("저장된 문자열의 길이 : " + buf.length());
    System.out.println("버퍼 크기 : " + buf.capacity());
    buf.append("0123456789").append("가나다라");
    System.out.println(">>추가 문자열(14자) 저장 후");
    System.out.println("buf : " + buf); //원본문자열이 변경된다.
    System.out.println("buf.toString() : " + buf.toString());
    System.out.println("저장된 문자열의 길이 : " + buf.length());
    System.out.println("버퍼 크기 : " + buf.capacity());

    //2] void trimTosize() : 저장된 문자열 길이만큼 버퍼 크기를 줄인다
    System.out.println("[trimTosize() 메소드]");
    buf.trimToSize();
    System.out.println("버퍼 크기 : " + buf.capacity());

    //3]StringBuffer delete(int start, int end)
    // :start인덱스부터 end-1 인덱스까지의 문자열을 삭제
    System.out.println("[delete() 메소드]");
    buf.delete(4, 14);
    System.out.println("삭제 후 buf : " + buf);

    //4]StringBuffer deleteCharAt(int index)
    //:index위치의 하나의 문자 삭제
    buf.deleteCharAt(3).deleteCharAt(3);
    System.out.println("삭제 후 buf : " + buf);

    //5]StringBuffer insert(int index, String str)
    //index 위치에 특정 문자열 삽입
    System.out.println("[insert() 메소드]");
    System.out.println(buf.insert(4, "JAV").insert(0, "다라"));

    //6]StringBuffer replace(int start,int end,String str)
    //  start인덱스부터 end-1인덱스까지의 문자열을
    //  str로 바꾼다
    System.out.println("[replace() 메소드]");
    System.out.println(buf.replace(2, 5, "JAVA"));

    //[특정 문자열로 초기화 하면서 StringBuffer 객체 생성]
    buf = new StringBuffer("123456789");
    System.out.println("buf : " + buf);
    System.out.println("buf.toString() : " + buf.toString());
    System.out.println("저장된 문자열의 길이 : " + buf.length());
    System.out.println("버퍼 크기 : " + buf.capacity());

    //7]StringBuffer reverse(): 문자열을 반대로 배치
    System.out.println("[reverse() 메소드]");
    System.out.println(buf.reverse());

    //※타입이 다른 참조형(클래스)끼리는 형변환 및 대입연산 불가
    //단,두 타입이 서로 상속관계에 있다면 가능
    //buf = str; //[x]
    //str = (String)buf; //[x]
    str = "HELLO WORLD";
    //str.reverse(); //[x] 버퍼가 아니라 불가능
    buf = new StringBuffer(str);
    System.out.println(buf.reverse());

    //문제] reverse() 메소드 만들어서 구현하기.
    System.out.println("[내가 만든 reverse()사용 : " + reverse(str));

  }///main

  private static String reverse(String str) {
    String reverseStr = "";
    char[] arrStr = str.toCharArray();

    for (int i = (str.length()-1); i >= 0; i--) {
      reverseStr += arrStr[i];
    }

    return reverseStr;
  }///reverse method
}///class
