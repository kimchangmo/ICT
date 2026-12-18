package console.academy;

public class Teacher extends Person {
  String subject;

  public Teacher(String name, int age, String subject) {
    super(name, age);
    this.subject = subject;
  }

  @Override
  String getProfile() {
    return String.format("\uD83E\uDDD1\uD83C\uDFFB\u200D\uD83C\uDFEB %s 과목 : %s", super.getProfile(), subject);
  }

  @Override
  void printProfile() {
    System.out.println(getProfile());
  }
}///class
