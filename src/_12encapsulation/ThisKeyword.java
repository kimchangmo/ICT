package _12encapsulation;
/*
	this : “인스턴스화된” 객체 자신을 지칭한다
	  - 인스턴스형 멤버에 접근할때 사용하는 키워드
	    (반드시 static이 안붙은 인스턴스형메소드 안에서만 사용가능)

	  - this 키워드는 정적 메서드안에서 사용할 수 없다.(static 아니니까)

	  - ※지역변수와 멤버변수(필드) 구분할때(충돌할때) 주로 사용
*/
public class ThisKeyword {
  //[인스턴스형 멤버]
  int instanceVar, anotherInstanceVar;
  void instanceMethod() {
    //this는 "인스턴스형 메소드 안에서만" 사용 가능
    //this. 으로 하면 자기 자신의 인스턴스형 멤버가 모두 뜬다
    System.out.println(this.instanceVar);
    //System.out.println(this.staticVar); //정적 멤버도 접근 가능(but 권장하지않는다)
  }

  //[정적 멤버]
  static int staticVar;
  static void staticMethod() {
    //정적 메소드 안에서는 this 사용 불가
    //System.out.println(this.instanceVar);
  }

  void initialize(int instanceVar, int another, int staticVar) {
    //※지역변수(매개변수)와 멤버변수(필드)가 같은 지역안에서 사용될때
    // 이름이 같은 경우 지역변수가 우선한다
    //instanceVar = instanceVar;
    this.instanceVar = instanceVar; //this. 붙이면 멤버변수(필드)로 인식
    anotherInstanceVar = another; //구분되니까 this. 안써도됨
    //staticVar = staticVar;
    ThisKeyword.staticVar = staticVar; //정적 멤버는 클래스명.멤버변수로 접근
  }

  public static void main(String[] args) {
    ThisKeyword thisKeyword = new ThisKeyword();
    thisKeyword.initialize(10, 20, 30);
    System.out.println("ThisKeyword.instanceVar : " + thisKeyword.instanceVar);
    System.out.println("ThisKeyword.anotherInstanceVar : " + thisKeyword.anotherInstanceVar);
    System.out.println("ThisKeyword.staticVar : " + staticVar);
  }///main
}///class
