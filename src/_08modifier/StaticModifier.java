package _08modifier;
/*
	- 멤버는 크게 정적멤버와 인스턴스형 멤버로 나눈다

	-멤버 변수나 멤버 메소드 앞에 static이라는 modifier가
	 붙으면 정적 멤버 이다.
	 예] int age; //인스턴스형 멤버변수
	     static int age; //정적 멤버변수
	     public void method(){}; //인스턴스형 메소드
	     public static void method(){}; //정적 메소드
	     단,class앞에는 static을 붙일 수 없다

	※ 정적멤버(상수 ,변수 혹은 메소드)의 메모리는 JVM에서
	  클래스를 로드할 시점에 생기고
	  인스턴스형 멤버는 JVM에서 인터프리터 시 new 해서 인스턴스화 할때 메모리가
	  생성된다.(즉 new연산자로 인스턴스화 할때 생긴다)

	※ 클래스의 멤버에 접근시 접근 방법
		1]인스턴스형 멤버 :
		   클래스명 인스턴스변수 = new 생성자();
		   인스턴스변수.멤버;
		2]정적 멤버 :클래스명.멤버

	※ 정적 멤버는 모든 객체가 공유한다 즉 메모리에 하나만 생성된다

	※ 필드(멤버 변수)에 저장된 데이타를 사용하지 않고
	  매개변수에만 전달된 데이타로 일을 처리하는 메소드에는
	  보통 static을 붙인다.
	  그래서 클래스명.메소드(인자들)로 호출한다
	  즉,인스턴스화 없이 호출할 수 있다
*/
class myStatic {
  //필드
  int instanceVar;
  static int staticVar;

  //메소드
  void instanceMethod() {
    System.out.println("[인스턴스형 메소드]");
    //메모리에 올라가는 시점이 메소드와 동일하므로 여기선 사용가능
    System.out.println(instanceVar);
  }

  static void staticMethod() {
    //정적 메소드 안에서는
    //인스턴스형 멤버(변수, 메소드 등) 을 사용할수 없다.
    //System.out.println(instanceVar);
    System.out.println(staticVar);
  }
}

public class StaticModifier {

  void instanceMethod() {

  }
  static void staticMethod() {

  }

  public static void main(String[] args) {
    //클래스명.정적 멤버 : 인스턴스화 불필요
    System.out.println(myStatic.staticVar);
    myStatic.staticMethod();

    //인스턴스형 멤버는 인스턴스화(new) 해서 접근 : 인스턴스변수.인스턴스형 멤버
    myStatic ms1 = new myStatic();
    myStatic ms2 = new myStatic();
    //인스턴스화 한 다음에야 사용가능
    System.out.println(ms1.instanceVar);
    ms1.instanceMethod();

    staticMethod();
    //instanceMethod(); //[x] 인스턴스화 전이라 안됌
    StaticModifier sm1 = new StaticModifier();
    sm1.instanceMethod();
  }///main
}///class
