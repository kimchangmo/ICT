package _06abstraction;

//[클래스의 객체 생성]
//  클래스명 인스턴스변수 = new 클래스명(); //클래스명()는 생성자
//[클래스의 멤버 접근]
//  인스턴스변수.멤버~ //.을 레퍼런스 연산자라 한다.

public class PersonApp {
  public static void main(String[] args) {
    //1] person 타입의 인스턴수 변수 선언
    //stack 영역에 person1이라는 이름의 메모리 생성(주소)
    Person person1;
    //2] new연산자로 Person타입의 메모리를 heap영역에 생성(실제 값 을 저장 및 불러오는곳)
    //인스턴스변수 person1에는 heap영역에 생성된 Person타입의 메모리 주소가 저장됨.
    /* [new연산자의 의미]
     * -Person클래스를 인스턴스화 한다
     * -Person클래스를 객체화 한다
     * -Person타입의 메모리를 heap영역에 생성한다
     * ※ 위 세가지는 모두 같은 의미
    */
    person1 = new Person();

    //주소가 찍힌다.
    System.out.println("person1 = " + person1);

    //멤버 변수(필드) 초기화
    person1.name = "Kim";
    person1.age = 99;
    person1.weight = 123.4;
    //멤버 메소드 실행
    person1.printPerson(); //System.out.println(person1.getPerson()); 와 같다
    person1.eat();
    person1.sleep();

    //3] 인스턴스 변수 선언과 동시에 메모리 할당
    Person person2 = new Person();
    System.out.println("person2 = " + person2); //주소
    //멤버 변수(필드) 초기화
    person2.name = "Lee";
    person2.age = 13;
    person2.weight = 20.3;
    //멤버 메소드 실행
    person2.printPerson(); //System.out.println(person1.getPerson()); 와 같다
    person2.eat();
    person2.sleep();
  }///main
}///class
