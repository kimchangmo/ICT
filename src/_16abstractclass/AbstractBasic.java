package _16abstractclass;

/*
[추상 클래스-불완전한 설계도]
1]class 앞에 abstract(modifier)를 붙이면
  그 클래스는 추상 클래스가 된다
2]어떤 클래스가 추상 메소드를 가지면
  그 클래스를 반드시
  추상 클래스로 만들어 줘야 한다
  단, 추상 메소드가 없어도 abstract만 붙이면
  추상 클래스가 될 수 있다.

  ※추상 메소드란?
    - 메소드 앞에 abstract키워드가 붙은 것
    - 메소드 원형만 있고 구현부가 없는것
      예] 접근지정자 abstract 반환타입 메소드명([매개변수]);
    - 추상 메소드는 오버라이딩이 목적이다

3]추상 클래스는 인스턴스화 할 수 없다.즉 메모리에 객체를
  생성할 수 없다 즉 new연산자로 메모리를 할당 할 수 없다.

4]추상클래스는 상속이 목적이다

5]추상 클래스를 상속받은 자식클래스(sub class)에서는
   만약 추상 클래스가(super class) 하나라도 추상 메소드를
   가지고 있다면 반드시 오버라이딩 해야 한다
   즉 동일한 API를 사용할 수 있다.


6]만약 자식클래스에서 부모클래스의 추상메소드를 오버라이딩 하지
  않으려면 자식도 추상 클래스로 만들어야 한다

7] 추상클래스는 new해서 인스턴스화 할 수 없지만
     추상클래스 타입의 인스턴스 변수에
     자식클래스의 메모리를 할당 할 수 있다(Heterogenious)

*/

//추상 클래스1] - 추상 메소드가 없는 추상 클래스
abstract class NoHavingAbstractMethod {
  public static final int MAX_INT = Integer.MAX_VALUE;
  int instanceVar;
  static int staticVar;

  void instanceMethod() {}
  static void staticMethod() {}

}////////NoHavingAbstractMethod

//추상 클래스2] - 추상 메소드가 있는 추상 클래스
abstract class HavingAbstractMethod {
  //추상 메소드를 멤버로 가지면 그 클래스는 반드시 추상 클래스가 되야 한다.
  abstract void abstractMethod(); //추상 메소드

}/////////HavingAbstractMethod

//추상 메소드 없는 추상 클래스 상속
class NoHavingChild extends NoHavingAbstractMethod {

}////////////NoHavingChild

//추상 메소드 있는 추상 클래스 상속 1
class HavingChild extends HavingAbstractMethod {
  //의무적으로 추상 메소드를 오버라이딩
  @Override
  void abstractMethod() {

  }

}/////////////HavingChild

//추상 메소드 있는 추상 클래스 상속 2
//  - 의무적으로 추상 메소드를 오버라이딩 하지 않으려면
//    자신을 추상클래스로 정의하면 된다
abstract class HavingChildNoOverriding extends HavingAbstractMethod {

}///////////////HavingChildNoOverriding

public class AbstractBasic {
  public static void main(String[] args) {
    //1. 추상 클래스는 인스턴스화 불가
    //'NoHavingAbstractMethod' is abstract; cannot be instantiated
    //NoHavingAbstractMethod nam = new NoHavingAbstractMethod(); //[x]

    //2. 추상클래스 타입의 인스턴스 변수에 자식클래스 타입의 메모리 할당-이질화]
    NoHavingAbstractMethod nam = new NoHavingChild();
    //3. 정적 멤버는 자식 클래스명 혹은 부모 클래스(추상클래스)명 접근
    NoHavingAbstractMethod.staticMethod();
    NoHavingChild.staticMethod();

  }///main
}///class
