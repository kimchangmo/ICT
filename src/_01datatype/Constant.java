package _01datatype;
//	<<상수>>
//  저장된 값이 절대 변하지 않은 메모리의 한 종류
//  선언 방법: final 자료형 상수명 = 초기값;
// 	상수 선언 후 중간에 값을 변경하면 에러
// 	상수명은 일반 변수명과 구분하기 위해서 보통 대문자로 선언한다
// 	상수는 "프로그램의 가독성"을 높이고 "유지 보수"시에도 유리하다
// 	혹은 고정된 데이타를 상수로 선언한다

// ※클래스 블락 안이 아닌 특정 블락(지역)에서 선언된 변수를 지역 변수
// 특정 블락(지역)에서 선언된 상수를 지역 상수라 한다
// 보통 상수는 클래스 블락 안에서 선언한다

// 클래스 블락 안에는 선언과 관련된 명령문(변수선언,메소드 정의등)만 올 수 있다
// 일반 실행과 관련된 명령문은 올 수 없다
// 예
// int num=10;//변수 선언(가능)
// num = num +1;//일반 실행 명령문(불가)
public class Constant {
  static int b = 10; //O : 선언이니까 가능
  //b = 10; //X : 클래스 블락 안에서 명령어 사용 불가
  static final double PI = 3.14;
  //프로그램의 가독성을 높이기위한 상수 선언
  static final int 가위 = 1;
  static final int 바위 = 2;
  static final int 보 = 3;

  public static void main(String[] args) {
    System.out.println(PI);
    //PI = 3.141592653589793; //X
    final String NickName; //지역상수는 선언시 초기화 안해도 된다.
    //System.out.println("NickName = " + NickName); //사용은 할수없음.
    NickName = "ICT";
    System.out.println("NickName = " + NickName); //O
    //NickName = "ICT123"; //X

    int computer = 2, user = 3;
    System.out.println("컴퓨터 LOSE : 가독성이 낮다.");
    System.out.println();

    computer = 바위;
    user = 보;
    System.out.println("컴퓨터 LOSE : 가독성이 높다.");
    System.out.printf(
        """
        컴퓨터 : %d
        사용자 : %d%n
        """
        .formatted(computer, user)
    );
  }/////main
}/////class
