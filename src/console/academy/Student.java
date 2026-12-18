package console.academy;

public class Student extends Person {
  String studentIdNumber;

  public Student(String name, int age, String studentIdNumber) {
    super(name, age);
    this.studentIdNumber = studentIdNumber;
  }

  //[메소드]
  @Override
  String getProfile() {
    return String.format("\uD83E\uDDD1\u200D\uD83C\uDF93 %s 학번 : %s", super.getProfile(), studentIdNumber);
  }

  @Override
  void printProfile() {
    System.out.println(getProfile());
  }
}///class
