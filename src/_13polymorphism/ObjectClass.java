package _13polymorphism;
/*
	-자바의 모든 클래스의 최상위 부모는 Object클래스이다
	-Object클래스의 toString()메소드는 객체의 주소를
	 String으로 반환해주는 메소드다
	-Object클래스의 equals()메소드는
	 두 객체 간의 인스턴스 비교
	 즉 주소값 비교,주소가 같으면 true,다르면 false반환
	 Object클래스의 String toString()메소드]
			 :객체의 주소를 문자열로 반환
			  패키지명.클래스명@주소(16진수)
	 ※toString()메소드 오버라이딩시 반드시 hashCode()메소드도 오버라이딩하자
	 Object클래스의 boolean equals()메소드]
	        : 비교 클래스의
	          인스턴스변수.equals(대상클래스의 인스턴스변수)
	          두 객체의 주소비교
*/

class MyClass {
  int data;

  public MyClass(int data) {
    this.data = data;
  }
  //[실제 저장된 데이타가 반환되도록 toString()메소드 오버라이딩]
  @Override
  public String toString() {
    return String.valueOf(data);
  }
  //[실제 저장된 데이타를 비교되도록 equals(Object)메소드 오버라이딩]
  @Override
  public boolean equals(Object obj) {
    if(obj instanceof MyClass) { //MyClass 타입인 경우
      MyClass mc = (MyClass) obj;

      if(this.data == mc.data) { //값이 같은 경우
        return true;
      } else {
        return false;
      }

    }

    return false;
  }

}///////////////////

class Point {
  int x,y;

  public Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  //문1]"x=10,y=20"처럼 반환하도록 toString() 메소드를
  //    오버라이딩 하여라
  @Override
  public String toString() {
    return "x=" + x + ",y=" + y;
  }


  //문2]저장된 x좌표와 y좌표가 같은지 비교하도록
  //    equals()메소드를 오버라이딩 하여라
  @Override
  public boolean equals(Object obj) {
    if (obj instanceof Point) {
      Point point = (Point) obj;
      if(this.x == point.x && this.y == point.y) {
        return true;
      }
    }

    return false;
  }

}//////////////////

public class ObjectClass {
  public static void main(String[] args) {
    MyClass mc1 = new MyClass(10);
    MyClass mc2 = new MyClass(10);
    System.out.println("[두 객체의 toString()호출]");
    System.out.println("mc1.toString() : " + mc1.toString());
    System.out.println("mc2.toString() : " + mc2.toString());
    System.out.println("[두 객체의 equals()호출]");
    System.out.println("값 비교 : " + mc1.equals(mc2));

    Point pt1 = new Point(10, 20);
    Point pt2 = new Point(10, 20);
    System.out.println(String.format("pt1 : %s%npt2 : %s", pt1, pt2));
    System.out.println("[두 객체의 toString()호출]");
    System.out.println("pt1.toString() : " + pt1.toString());
    System.out.println("pt2.toString() : " + pt2.toString());
    System.out.println("값 비교 : " + pt1.equals(pt2));

  }///main
}///class
