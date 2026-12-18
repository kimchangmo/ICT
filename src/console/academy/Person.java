package console.academy;

public class Person {
  String name;
  int age;

  public Person() {
  }

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }

  //[메소드]
  String getProfile() {
    return String.format("이름: %s, 나이: %d", name, age);
  }

  void printProfile() {
    System.out.println(getProfile());
  }

}///class
