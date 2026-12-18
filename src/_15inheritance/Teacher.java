package _15inheritance;
//[Teacher is a Person 성립]
public class Teacher extends Person {
  //[필드]
  String subject; //과목

  //인자 생성자
  public Teacher(String name, int age, String addr, String subject) {
    this.name = name;
    this.age = age;
    this.addr = addr;
    this.subject = subject;
  }

  //[멤버 메소드]
  void teach() {
    System.out.println(String.format("%s샘이 %s과목을 가르치다", name, subject));
  }

  String getTeacher() {
    return String.format("%s, 과목 : %s", getPerson(), subject);
  }

  void printTeacher() {
    System.out.println(getTeacher());
  }

}///class
