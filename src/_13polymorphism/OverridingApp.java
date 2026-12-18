package _13polymorphism;

import java.time.LocalDate;

/*
오버라이딩(Overriding) - 재정의
상속시에 적용되는 개념 즉, 부모로부터 상속 받은 메소드의 구현부를
재 정의해서 사용하는 것
    - 메소드명이 동일해야 한다.
    - 메소드의 매개변수 갯수, 데이터 타입 및 순서가 모두  같아야 한다.
    - 메소드의 반환타입도 같아야 한다.
    - 접근 지정자는 부모와 같거나 부모보다 넓어야 한다

    - Exception의 경우 부모 클래스의 메소드와 동일하거나
      더 구체적인 Exception을
      발생시켜야 한다.

*/
public class OverridingApp {
  public static void main(String[] args) {
    //인스턴스 변수 : Child타입(자식)
    //메모리 : Child타입(자식)
    //변수와 메모리의 타입이 같은것을 동질화(Homogeneous) 라고한다.
    //자식이 상속받은 부모의 모든 멤버 뿐만아니라 자식의 모든 멤버에 접근가능
    // ※ 단, 인스턴스 변수가 부모 타입이든 자식 타입이든
    //   무조건 오버라이딩한 메소드가 호출된다

    System.out.println(">> [동질화(Homogeneous)]");
    Child c = new Child("가길동", 20, "Extend Field Of Child");
    System.out.println(">> [자식에서 확장한 멤버]");
    System.out.println("확장 필드 : " + c.newExtendField);
    c.NewExtendMethod(); //확장 메소드

    System.out.println(">> [오버로딩한 walk()메소드 호출");
    //오버라이딩 하지않은 메소드 호출
    c.walk(1004); //확장 메소드(오버로딩)
    c.walk(LocalDate.now()); //부모에서 상속받은 메소드

    System.out.println(">> [오버라이딩한 메소드 호출(4개)]");
    c.sleep(1004);
    c.exercise();
    System.out.println(c.getParent());
    c.printParent();

    //인스턴스 변수:Parent타입(부모)
    //메모리 : Child타입(자식)
    //이질화(Heterogeneous)->다형성의 하나다
    //※부모 타입의 인스턴스 변수로 자식에서 새롭게 확장한 멤버(변수,메소드등)에
    // 접근하려면 형변환 해야 한다.
    System.out.println(">> [이질화(Heterogeneous)]");
    Parent p = new Child("나길동", 30, "Extend Field Of Child2");
    System.out.println(">> [자식에서 확장한 멤버]");
    //System.out.println("확장 필드 : " + p.newExtendField); //[x] Cannot resolve symbol 'newExtendField'
    //p.NewExtendMethod(); //[x] Cannot resolve method 'NewExtendMethod' in 'Parent'
    System.out.println(">> [오버로딩한 walk()메소드 호출");
    c.walk(1004); //확장 메소드(오버로딩)
    System.out.println(">> [오버라이딩한 메소드 호출(4개)]");
    p.sleep(1004);
    p.exercise();
    System.out.println(p.getParent());
    p.printParent();

    System.out.println(">> 자식에서 확장한 멤버에 접근 : 형변환");
    System.out.println("확장 필드 : " + ((Child)p).newExtendField);
    Child c1 = (Child)p;
    System.out.println("확장 필드 : " + c1.newExtendField);

    ((Child) p).NewExtendMethod();
    c1.NewExtendMethod();

  }///main
}///class

/*
	다형성:
	1]오버로딩 - 같은 이름의 메소드를 한 클래스안에서
	             여러개 정의 가능(양념-매개변수)
	2]오버라이딩 - 상속 관계에서 부모의 메소드를
	               리모델링(외관은 그대로 안에만 변경)
	3]Heterogeneous(이질화)
		     전제 조건:두 클래스 사이에 상속 관계가 존재해야 함
			   부모타입 인스턴스변수 = new 자식타입생성자()

	예]
	부모타입의 인스턴스 변수에 자식타입의 메모리를 할당해서
	그 주소를 저장
	Person person = new Student();
	혹은
	Person person = new Person();
	Student student = new Student();
	person = student;

	부모타입의 인스턴스 변수가 접근 할 수 있는 범위
	1]부모로부터 상속받는 멤버
	2]자식에서 오버라이딩한 메소드가 우선 호출됨.

	※자식에서 새롭게 정의한 멤버(변수,메소드등)는
			접근 불가.(오버로딩한 메소드도 포함)

	※잇점 : 메소드의 매개변수를 부모 타입으로 정의시
	        모든 자식타입을 저장할 수 있음으로
	        자식 클래스 수만큼 메소드를 오버로딩 할 필요 없다
	        예] Object클래스의 객체.equals(Object)

	- Homogeneous(동질화)
	  같은 타입의 인스턴스 변수에 같은 타입의
	  메모리 주소를 저장

	  예]
	  Student st = new Student();
*/
