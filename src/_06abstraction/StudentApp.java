package _06abstraction;

/*
	클래스명.java파일에 여러 개의 class를 정의할때는
	main메소드가 있는 클래스에 public을 붙여라
	그 외 클래스는 public생략(패키지 접근 지정자 사용)
	※원칙은 클래스명.java파일당 내가 정의한 클래스 하나 선언
*/
class Student {
  //필드들
  String stNumber; //학번 속성
  Person person;
  Person another = new Person();

  //멤버 메소드
  void study() {
    System.out.println(person.name + "이(가) 공부하다");
  }

  void printStudent() {
    person.printPerson();
    System.out.println("학번 : " + stNumber);
  }
}///Student class

public class StudentApp {
  public static void main(String[] args) {
    Student student1 = new Student();
    System.out.println("student1 = " + student1);
    //student1.printStudent(); //person에 메모리 할당 안되어있어서 런타임(실행) 오류
    System.out.println("주소 대입 전 : " + student1.person);

    //해결방법 1] Person타입의 메모리 생성해서 주소 대입
    student1.person = new Person();
    System.out.println("주소 대입 후 : " + student1.person);
    student1.printStudent();
    //초기화
    student1.person.name = "Park";
    student1.person.age = 20;
    student1.person.weight = 70;
    student1.stNumber = "201421296";
    System.out.println("[초기화 후]");
    student1.printStudent();

    //해결방법 2] another의 주소값을 person에 대입해서 변수 초기화해서사용
    student1.person = student1.another;
    System.out.println("student1.person 주소 : " + student1.person);
    System.out.println("student1.another 주소 : " + student1.another);
    //초기화(another 와 person이 같은 주소를 가지기때문에 heap에 있는 값도 동일하게 출력)
    student1.person.name = "Hell"; // = student1.another.name = "Hell";
    student1.person.age = 30; // = student1.another.age = 30;
    student1.person.weight = 80; // = student1.another.weight = 80;
    student1.stNumber = "202621296";
    System.out.println("[초기화 후]");
    student1.printStudent();
  }///main
}///class
