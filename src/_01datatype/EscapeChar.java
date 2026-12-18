package _01datatype;
/*
		<<Escape문자>>
		출력시 원하는 형식에 맞게 출력하기 위해 사용하는 문자로
		특정 문자(소문자 알파벳) 앞에 \을 붙이면
		그 특정 문자는 어떤 특수한 기능을 함.
		이스케이프 문자는 모든 “”안에서 사용할 수 있다
		이스케이프 문자는 모두 소문자여야 한다
		예] “HitHomeRun” => 여기서 t는 일반 문자를 의미
		“Hi\tHomeRun” =>여기서 t는 \와 결합해서 탭만큼 띄어쓰는
		                기능을 하는 이스케이프 문자가 됨.
*/
public class EscapeChar {
  public static void main(String[] args) {
    // \t : 탭만큼 들여쓰기
    System.out.println("HitHomeRun");
    System.out.println("Hi\tHomeRun");
    System.out.println("");
    // \n : 줄바꿈
    System.out.print("Wellcome To Java!\n");
    System.out.print("Hi Java!\n");
    System.out.print("Let's Do it. \nGo Fighting\n");
    System.out.println("");
    // \r : 커서를 해당 줄에서 맨 처음으로
    System.out.println("My Nickname IS Superman\rXX");

    System.out.println("나의 닉네임은 '스마트 보이' 입니다.");
    System.out.println("나의 닉네임은 \'스마트 보이\' 입니다.");
    System.out.println("");

    //System.out.println("나의 닉네임은 "스마트 보이" 입니다.");
    System.out.println("나의 닉네임은 \"스마트 보이\" 입니다.");
    System.out.println("");

    System.out.println("D:\nDrive\table");
    System.out.println("D:\\nDrive\\table");
  }/////main
}/////class
