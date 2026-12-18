package _15inheritance;
/*
	super:
	-인스턴스화된 부모 클래스를 지칭한다.
	-즉 부모 클래스의 멤버(인스턴스형 멤버)에 접근할때 사용
	-※자식 클래스와 부모 클래스의 멤버(메소드,변수)명이 동일할때 구분해주기 위한 키워드
	-정적 메소드안에서 사용 불가(this와 같다)

	super():부모의 기본 생성자 호출
	        자식의 생성자 안에서만 호출 가능
	        명시적으로 this()와 super()동시 호출 불가
	        자식의 생성자에서 super()를 명시하지 않아도
	        자동으로 부모의 기본 생성자를 먼저 호출한다
	        만약 부모의 기본 생성자가 아닌 인자 생성자를 호출하려면
	        직접 super(인자들)를 이용해서 호출해주면 된다.

	 =====================================================
	          super()         |         this()
	 =========================+===========================
	 부모의 생성자 호출       | 자신의 생성자 호출
	 =========================+===========================
	 자식의 생성자 안에서 호출| 자신의 생성자 안에서 호출
	 =========================+===========================
	                항상 첫문장에 기술
	 =====================================================
	 this()와 super()는 한 생성자 안에서 동시에 호출 불가
	 =====================================================
*/
public class Dog extends Animal {
  String dogKind;
  int year;

  //인자 생성자
  public Dog(String species, int year, String gender, String dogKind) {
    //this.species = species;
    //this.year = year; //Dog의 year필드
    //this.gender = gender;
    super(species, year, gender); //이제 year가 부모에게 넘어감.
    this.dogKind = dogKind;
  }

  //메소드
  void bark() {
    //Dog의 year
    //System.out.println(String.format("%s살인 %s가 짖다", year, dogKind));
    //Animal의 year
    System.out.println(String.format("%s살인 %s가 짖다", super.year, dogKind));
  }

  //관련없는 클래스에서 부모의 필드값 읽기용
  int getSuperYear() {
    return super.year;
  }

}///class
