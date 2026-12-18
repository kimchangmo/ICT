package _08modifier;

public class StaticBlock {

  //필드
  //인스턴스형 멤버
  int instanceVar;
  void instanceMethod() {}
  //정적 멤버
  static int staticVar;
  static void staticMethod() {}

  //static블락 : JVM의 Class Loader시점에 “실행되는 블락“으로
  //             같은 클래스의 main() 메소드 안의 코드 보다 먼저 실행 된다
  //             또한 다른 클래스에서 인스턴스화 할때는
  //             생성자보다 먼저 실행되는 블락이다
  static {
    System.out.println("static 블락입니다.");
    //System.out.println(instanceVar); //[x]
    //instanceMethod(); //[x]
    staticMethod();

    int localVar = 1004;
    System.out.println("localVar = " + localVar);
  }
  //생성자
  public StaticBlock() {
    System.out.println("StaticBlock의 생성자");
  }

  public static void main(String[] args) {

  }///main
}///class
