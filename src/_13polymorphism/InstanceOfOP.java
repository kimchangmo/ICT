package _13polymorphism;
/*
[instanceof 연산자]


• 두 클래스간의 “형 변환이 가능한지 판단“하는 연산자.
• 해당 인스턴스 변수가 어떤 타입의 변수인지 판단하는 연산자.
• 두 클래스간의 상속관계가 있어야 한다.즉 is a 관계가 성립해야 한다..
• 해당 인스턴스변수가  해당 타입이면  true ,아니면 false.

형식]
인스턴스변수 instanceof 클래스타입

*/
public class InstanceOfOP {
  public static void main(String[] args) {
    //1]두 클래스간 상속 관계가 존재 하지 않을때
    String str = new String("JAVA");
    StringBuilder builder = new StringBuilder();

    //상속관계가 없을때 대입 연산 및 형변환 불가
    //str = buf; //buf = str //[x]
    //str = (String)buf; //[x] buf = (StringBuilder)str;


    //※상속관계가 없을때 instanceof연산자 사용시 컴파일 에러
    // 즉,instanceof연산자는 두 클래스간의 상속관계가 있어야 사용 가능
    //System.out.println(str instanceof StringBuilder); //[x]
    //System.out.println(builder instanceof String); //[x]

    System.out.println(str instanceof String);
    System.out.println(str instanceof Object);

    //상속관계가 있을때 대입 연산 및 형변환 가능
    Object obj = new Object();
    //String strObj = obj; //[x] 컴파일 에러

    //ClassCastException
    //String strObj = (String)obj; //[x] 런타임 에러. 컴파일 에러는 해결

    //형 변환하기전 instanceof로 형변환 가능 여부 판단
    System.out.println(obj instanceof String); //false (형변환 불가 라는 뜻)
    if(obj instanceof String) {
      String strObj = (String)obj;
      System.out.println("형변환이 일어 났어요 : 1번");
    }

    obj = new String();
    System.out.println(obj instanceof String);//true(형변환 할수 있다라는 의미)
    if(obj instanceof String){
      String str0bj = (String)obj;
      System.out.println("형변환이 일어 났어요 : 2번");
    }


  }///main
}///class
