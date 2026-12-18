package _17interface;
/*
-클래스가 객체의 설계도라면 인터페이스는 클래스의 설계도라 할 수 있다
 ※클래스는 인터페이스를 상속받을 수 있지만 인터페이스는 클래스를 상속 받을 수 없다.

-자바는 단일 상속이 원칙이나 인터페이스를 이용해서
 다중 상속을 구현할 수 있다.
 ,(콤마)로 구분해서 여러개의 인터페이스를
 상속 받을 수 있다.

-추상 클래스처럼 상속이 목적으로 상속받은 클래스는
 추상 메소드를 오버라이딩해야 하기때문에
 동일한 API(메소드)를 사용할 수 있다.

-멤버로는 추상 메소드와 상수(final변수)로만 구성된다.

-접근지정자는 public과 default접근지정자만 가질 수 잇다
 modifier(static,final)는 가질 수 없다.

-인터페이스에 있는 추상 메소드는 public과 abstract란
 키워드를 생략한다.

 자식의 오버라딩 메서드에서는 반드시 public을 붙여야 한다.

 -인터페이스의 상수 또한 public static final을 생략해도, 컴파일러가 자동으로 붙여준다.

 -클래스가 인터페이스를 상속받을때는 implements키워드
   인터페이스가 인터페이스를 상속받을때는 extends키워드

 - 인터페이스는 생성자가 없다
*/


//[인터페이스]
interface MyInter1 {
  //public MyInter1(){}; //[x]Constructor is not allowed in interface
  //[상수]
  //  - 인터페이스명이나 상속받은 클래스명으로 접근
  public static final int MAX_INTEGER = Integer.MAX_VALUE;
  double MAX_DOUBLE = Double.MAX_VALUE; //public static final 생략된 거와 같다.

  //[추상 메소드]
  public abstract void abstractMethodNoOmit();
  void abstractMethodOmit();//public abstract 생략된 거와 같다.

}

interface MyInter2 {
  void abstractMethod(); //접근지정자 public
}

//[추상 클래스]
abstract class AbstractClass {
  //추상 클래스의 추상메소드 정의시 abstract생략불가
  abstract void abstractClassMethod(); //접근지정자 package
}

//[Concrete Class]
//  - 클래스가 인터페이스 상속시는 implements
//  - 인터페이스의 추상메소드는 오버라이딩시 public으로 지정된다
class MYClass extends AbstractClass implements MyInter1, MyInter2 {

  //추상 클래스의 추상 메소드
  @Override
  void abstractClassMethod() {} //접근지정자 package
  //인터페이스의 추상 메소드들
  //  - 접근 지정자는 public으로 오버라이딩
  @Override
  public void abstractMethodNoOmit() {}

  @Override
  public void abstractMethodOmit() {}

  @Override
  public void abstractMethod() {}

}

//인터페이스간 상속은 extends키워드
interface MyInter3 extends MyInter1, MyInter2 {}

public class InterfaceBasic {
  public static void main(String[] args) {
    //1]인스턴스화 불가
    // 'MyInter1' is abstract; cannot be instantiated
    //MyInter1 mi1= new MyInter1();//[x]

    //2]이질화 가능
    MyInter1 mi1 = new MYClass();
    mi1.abstractMethodNoOmit();
    mi1.abstractMethodOmit();

    //MyInter2의 메소드 오버라이딩
    ((MYClass)mi1).abstractMethod();
    //AbstractClass의 메소드 오버라이딩한 메소드
    ((MYClass)mi1).abstractClassMethod();

    //3]정적 멤버 접근
    //  - 인터페이스명 혹은 인터페이스를 상속받은 자식 클래스명으로 접근
    System.out.println(MyInter1.MAX_DOUBLE);
    System.out.println(MYClass.MAX_DOUBLE);
    System.out.println(MyInter3.MAX_DOUBLE);

  }///main
}///class
