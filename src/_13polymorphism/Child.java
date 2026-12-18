package _13polymorphism;

public class Child extends Parent{
  //[필드]
  String newExtendField; //자식에서 새롭게 확장한 멤버

  //[인자 생성자]
  public Child(String name, int age, String newExtendField) {
    super(name, age);
    this.newExtendField = newExtendField;
  }

  //[메소드]
  void NewExtendMethod() {
    System.out.println("자식에서 새롭게 확장한 메소드");
  }

  private void eat() {
    System.out.println("자식이 먹다 : private");
  }

  /*
    @Override 어노테이션(Annotation)
      - 주석의 일종으로 특수한 주석이다
      - 컴파일러에게 “아래 메소드는 오버라이딩한 메소드야“라고 알려주는 주석이다
      - 만약 오버라이딩 규칙에 맞지 않는 메소드 위에 붙이면 빨간줄이 생긴다
  */
  @Override
  public String sleep(int age) {
    System.out.println("자식이 잔다 : public - 오버라이딩");
    return null;
  }

  //부모의 접근 지정자보다 범위가 좁은 접근 지정자 지정시
  //[[x] cannot reduce visibility from 'protected' to 'package-private'
  //@Override
  //int walk(LocalDate date) {
  //  System.out.println("자식이 산책한다 : protected");
  //  return 0;
  //}

  //walk는 오버라이딩 안된 상태
  int walk(int age) {
    System.out.println("자식이 산책한다 : 오버로딩(자식에서 새롭게 확장한 멤버와 같다)");
    return 0;
  }

  @Override
  public void exercise() {
    //super.exercise();
    System.out.println("자식이 운동한다 - 오버라이딩");
  }

  @Override
  String getParent() {
    return String.format("%s 자식필드 : %s(오버라이딩)", super.getParent(), newExtendField);
  }

  @Override
  void printParent() {
    //super.printParent();
    System.out.println(getParent());
  }
}///class
