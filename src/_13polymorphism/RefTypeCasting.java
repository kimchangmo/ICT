package _13polymorphism;

/*
참조형 사이의 형변환(Type Casting)

 - 두 클래간의 “상속 관계가 존재“할때 형변환이 가능하다.
 - 형 변환시 타입 캐스팅 연산자 : (자료형) 사용
 - 부모클래스 -> 자식클래스의 인스턴스에 저장(Down Casting)
 - 자식클래스 -> 부모클래스의 인스턴스 저장(Up Casting)

[업 캐스팅]
	부모의 인스턴스 변수 = 자식의 인스턴스 변수;//[O]
	묵시적 형변환
	즉 캐스팅 연산자를 사용할 필요가 없다.

[다운 캐스팅]

	자식타입의 인스턴스 변수= (자식타입)부모의 인스턴스변수
	강제적 형변환 즉 캐스팅 연산자 사용
	※
 	만약에 부모의 인스턴스변수에
 	자식의 인스턴스 변수가
 	저장되어 있지 않다면
 	다운캐스팅 하더라도 실행시 에러

 	다운캐스팅 조건: 반드시 부모의 인스턴스 변수에 자식의
 	            인스턴스 변수가 저장되어 있어야 한다

	※두 클래스간 상속관계가 존재시만-주소 대입 연산 및 형변환 가능
*/
class Base {
  void base() {
    System.out.println("Base(부모)의 메소드 : base");
  }
}////////

class Derived extends Base {
  void derived() {
    System.out.println("Derived(자식)에서 확장한 메소드 : derived()");
  }

  @Override
  void base() {
    System.out.println("Derived(자식)에서 오버라이딩한 메소드 : derived()");
  }
}////////

public class RefTypeCasting {
  public static void main(String[] args) {
    Base base = new Base();
    //Derived derived = base; //[x]
    //Derived derived = (Derived) base; //[x] 런타임에러

    base = new Derived(); //업 캐스팅
    base.base(); //오버라이딩한 메소드가 호출됨
    //base.derived(); //[x] 형변환 해야 접근 가능

    Derived derived = (Derived) base; //다운 캐스팅
    derived.base(); //오버라이딩한 메소드가 호출됨
    derived.derived();

  }///main
}///class
