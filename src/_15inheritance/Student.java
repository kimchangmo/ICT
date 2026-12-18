package _15inheritance;

public class Student extends Person { //Person 상속(재사용)
  //Person에서 정의한 이름과 나이와 주소는 재사용
  public String stNumber; //학번. Student클래스에서 새롭게 확장한 멤버변수(필드)

  //기본 생성자
  public Student() {
    super(); //Person의 기본생성자
    System.out.println("Person(자식)의 기본 생성자");
  }

  //인자 생성자
  public Student(String name, int age, String addr, String stNumber) {
    //super(); //기본생성자 생략
    this.name = name;
    this.age = age;
    this.addr = addr;
    this.stNumber = stNumber;

    System.out.println("Student(자식)의 인자 생성자");
  }

  //[멤버 메소드] : Person에서 만든 메소드는 재사용
  void study() {
    System.out.printf("나이가 %s살인 %s가 공부한다%n", age, name);
  }

  public String getStudent() {
    return String.format("%s, 학번 : %s", getPerson(), stNumber);
  }

  public void printStudent() {
    System.out.println(getStudent());
  }

}///class
