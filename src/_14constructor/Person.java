package _14constructor;
/*
this()
	-자기 자신의 기본 생성자를 의미
	-항상 생성자안에서만 사용 가능
	-생성자 안에서도 맨 첫번째 문장에 와야한다.
	-필드보다 인자가 적은 생성자 안에서 필드 수만큼 인자를 가진
	 인자 생성자를 호출하기 위해서 주로 사용
*/
public class Person {
  String name;
  int age;
  String addr;

  //private Person() {} //다른 클래스에서 인스턴스화 불가하도록 막는다.

  //[생성자]
	/*
	 기본(default) 생성자:매개변수(인자)가 없는 생성자
	 형식]
	 public 클래스명() {
	 	//※클래스의 모든 생성자에는 기본적으로 부모의 기본 생성자가 호출된다
	 	//super()를 생략하더라도 자동으로 붙는다
	 	super();//부모의 기본 생성자
	 }
	  반환타입이 없다.
	  멤버변수 초기화에 주로 사용.
	  ※사용자가 기본 생성자를 정의하지 않으면 컴파일러가 자동으로 제공해줌
	*/

  public Person() {
    //super(); //Object의 기본 생성자
    //name = "태명";
    //age = 1;
    //addr = "부모님 주소";
    // =
    //this();//[x] 재귀호출. 계속해서 자기자신을 호출함
    this("태명", 1, "부모님 주소");

    System.out.println("기본 생성자");
  }

  //인자 생성자: 매개변수가 있는 생성자
  //※인자 생성자를 정의하면 기본(디폴트) 생성자를 더 이상 제공해주지 않는다.
  public Person(String name) {
    //this.name = name;
    //age = 1;
    //addr = "부모님 주소";
    // =
    this(name, 1, "부모님 주소");

    System.out.println("인자 생성자 : name");
  }

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
    addr = "부모님 주소";

    System.out.println("인자 생성자 : name, age");
  }

  public Person(String name, int age, String addr) {
    this.name = name;
    this.age = age;
    this.addr = addr;

    System.out.println("인자 생성자 : name, age, addr");
  }

  //멤버 메소드
  void printPerson() {
    System.out.print("""
        [%s님의 정보]
        나이 : %s
        주소 : %s
        """.formatted(name, age, addr));
  }

}///class
