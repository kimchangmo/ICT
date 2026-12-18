package _13polymorphism;

import java.time.LocalDate;

public class Parent {
  String name;
  int age;

  //기본생성자
  public Parent() {
    //super();
  }

  //인자 생성자
  public Parent(String name, int age) {
    this.name = name;
    this.age = age;
  }

  //[오버라이딩(Overriding) 학습을 위한 메소드]
  private void eat() {
    System.out.println("부모님이 드신다 : private");
  }

  String sleep(int age) {
    System.out.println("부모님이 주무신다 : package");
    return null;
  }

  protected int walk(LocalDate date) {
    System.out.println("부모님이 산책하신다 : protected");
    return 0;
  }

  public void exercise() {
    System.out.println("부모님이 운동하신다 : public");
  }

  static void staticMethod() {
    System.out.println("부모님의 정적 메소드");
  }

  //[정보 출력용 메소드들]
  String getParent() {
    return String.format("성함 : %s 연세 : %s", name, age);
  }

  void printParent() {
    System.out.println(getParent());
  }

}///class
