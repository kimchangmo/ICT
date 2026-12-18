package _15inheritance;
/*
클래스 상속:
 -단일 상속만 지원(클래스 하나만 상속받을 수 있다)
 -IS A 관계 성립해야 한다.
  자식 IS A 부모
 -extends 키워드 사용
 -private접근 지정자가 붙은 부모의 멤버는 상속은 받으나 접근 불가.

 -형식]
   접근지정자 [지정자] class 자식클래스명 extends 부모클래스명 {

		}
*/

//모든 클래스는 특정 클래스를 명시적으로 상속받지 않으면
//Object를 자동으로 상속 받는다

public class Person {
  public String name;
  public int age;
  public String addr;

  //부모의 인자 생성자 정의시 기본 생성자도 함께 정의하자.
  public Person() {
    System.out.println("Person(부모)의 기본 생성자");
  }

  public Person(String name, int age, String addr) {
    this.name = name;
    this.age = age;
    this.addr = addr;

    System.out.println("Person(부모)의 인자 생성자");
  }

  String getPerson() {
    return String.format("이름 : %s, 나이 : %s, 주소 : %s", name, age, addr);
  }

  void printPerson() {
    System.out.println(getPerson());
  }

}///class
