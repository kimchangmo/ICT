package _01datatype; //패키지 선언부

public class VariableDeclare {
  public static void main(String[] args) {
    System.out.println("[변수 선언 첫번째 = 선언따로 초기화 따로]");
    int num; //변수 선언
    //System.out.println(num); //지역변수는 초기화하지 않고 사용시 컴파일 오류
    num = 100; //변수 초기화(메모리 생성후 최초 값 할당)
    System.out.println(num);

    System.out.println("[변수 선언 두번째 = 선언과 동시에 초기화]");
    int initNum = 200;
    System.out.println("initNum = " + initNum);

    System.out.println("[변수 선언 세번째 = 동시에 같은 타입의 변수를 여러개 선언(초기화 포함)]");
    int fnum, snum = 1000, tnum;
//    System.out.println("fnum = " + fnum); //fnum이 초기화가 안되서 에러.
    System.out.println("snum = " + snum);
//    System.out.println("tnum = " + tnum);
    fnum = snum;
    System.out.println("fnum = " + fnum);
//    fnum = snum + tnum;
    tnum = 500;
    fnum = snum + tnum;
    System.out.println("fnum = " + fnum);

    int fNum; //대소문자를 구분하므로 선언 가능
  }///////////main
}//////////class
