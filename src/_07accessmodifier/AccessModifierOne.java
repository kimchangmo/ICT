package _07accessmodifier;
/*
	접근 지정자(Access Modifier):클래스와 클래스 사이 혹은 클래스의 멤버간의
	                             접근을 제한하는 기능을 가진 한정자
		                           Visivility Modifier라고 한다
  ※ private < package(생략형,default) < protected < public

	private :자기 클래스안에서만 접근가능. 다른 클래스에서는 접근 불가능
	public : 모든 클래스에서 접근 가능.단,패키지가 다를때는 import해야 한다
	패키지(생략형접근지정자,디폴트접근지정자) : 같은 패키지내에 있는 클래스들끼리는 접근 가능

	[접근지정자를 붙일 수 있는곳]:
    1]접근지정자 [modifier] class 클래스명
    2]접근지정자 [modifier] final 자료형 멤버상수=초기값:접근지정자와 modifier는
      순서는 상관없다.
      final 접근지정자 자료형 멤버상수=초기값
    3]접근지정자 [modifier] 자료형 멤버변수;
    4]접근지정자 [modifier] 반환타입 메소드명;

  단, class 앞에 붙일 수 있는 접근지정자는 public과 생략형(package)만 붙일 수 있다.
  결론: 인터페이스 와 클래스와 클래스의 모든 멤버에는 접근지정자를 붙일 수 있다.
*/

/*
public > protect > package > private
  - private = 같은 클래스파일 안에서만 접근가능
  - package = 같은 패키지 안에서만 접근가능
  - public = 패키지(디렉토리)가 다르더라도 접근가능(but 패키지가 다르면 import해서 사용해야함)
*/

class PackageClass{} //패키지 접근 지정자가 생략됨.

public class AccessModifierOne {
  //[필드]
  public int publicVar;
  int packageVar;
  private int privateVar;

  //[메소드]
  public void publicMethod() {
    //public int localVar = 1004; //지역변수에는 접근지정자 사용불가
    int localVar = 1004;
    privateMethod();
  }
  void packageMethod() {

  }
  private void privateMethod() {
    //private이 붙은 멤버는 자기 클래스 안에선 어디서든 접근 가능
    System.out.println(privateVar);
  }
}///class
