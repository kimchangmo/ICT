package _14constructor;
/*
1]생성자란?
: 객체가 생성될 때(인스턴스화) 최초로 실행되는  메소드를 의미.
2]생성자 특징
	- 생성자 이름은 클래스명과 동일해야 한다
	- 반환타입을 가져선 안된다.
	- 생성자의 접근 지정자로는 주로 public 지정자
3]생성자의 역할
	- 멤버 변수(필드)를 초기화 하는 일
	- 생성자를 정의하지 않았을 경우 컴파일러는
	  default(기본)생성자를 제공해줌
    - 인자 생성자를 하나라도 정의했다면, 그 때는 컴파일러가
	  default(기본)생성자를 제공 해주지 않는다.
	- 생성자를 다양하게 오버로딩 함으로써 다양한 초기값을 부여할 수 있다.
*/

//필드를 초기화하는 일반 메소드(initialize)를 가진 클래스
class Saram1 {
  //필드
  String name;
  String lastJumin;
  //필드 초기화 메소드
  void initialize(String name, String lastJumin) {
    this.name = name;
    this.lastJumin = lastJumin;
  }
  void print() {
    System.out.println(
        String.format("%s는 성별이 %s입니다",
            name,
            lastJumin.charAt(0) == '1' ? "남자" : "여자")
    );
  }
}///Saram1

class Saram2 {
  String name;
  String lastJumin;

  //[인자 생성자]로 필드 초기화
  public Saram2(String name, String lastJumin) {
    this.name = name;
    this.lastJumin = lastJumin;
  }

  void print() {
    System.out.println(
        String.format("%s는 성별이 %s입니다",
            name,
            lastJumin.charAt(0) == '1' ? "남자" : "여자")
    );
  }
}

public class Constructor01App {

  public static void main(String[] args) {
    Saram1 saram1 = new Saram1();
    //saram1.print(); //[x] - NullPointerException (초기화 메소드 호출 전)
    //필드 초기화 메소드 호출
    saram1.initialize("홍길동", "1234567");
    saram1.print(); //[o] - 초기화 메소드 호출 후

    //Saram2() : 인자 생성자 정의시 기본 생성자는 더 이상 자동으로 제공하지 않는다.
    //Saram2 saram2 = new Saram2(); //[x]
    Saram2 saram2 = new Saram2("가길순", "2345678");
    saram2.print();
  }///main
}///class
