package _14constructor;

public class Constructor02App {
  public static void main(String[] args) {
    //<private을 붙인 Person생성자인 경우>

    //인자 생성자만 정의시 - The constructor Person() is undefined
    //해결방법: 기본 생성자를 정의하거나 인자 생성자로 객체를 생성하거나

    //기본 생성자로 인스턴스화
    Person person = new Person();
    person.printPerson();
    //인자 생성자로 인스턴스화
    Person person1 = new Person("가길동");
    person1.printPerson();
    Person person2 = new Person("가길동", 20);
    person2.printPerson();
    Person person3 = new Person("가길동", 20, "종로");
    person3.printPerson();
  }///main
}///class
