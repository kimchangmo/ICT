package _02operator;
/*
		 -논리 연산자(이항 연산자 혹은 단항 연산자)의 결과값은 true,false이다.

		 && : and연산자(논리곱) 두 항이 참일때만 참이다
		 || : or연산자(논리합) 두 항 중의 하나라도 참이면 참(~또는 ,혹은)
		 !(단항 연산자) : not연산자(논리부정) 단항이 참이면 거짓,
		                  거짓이면 참(~아니다)
		 ^(이항연산자) : xor연산자(배타) 두 항이 서로 배타적일때 참
		                 두 항이 서로 같으면 거짓

		 -논리연산자의 우선 순위: ! > && > ||, ^
		 -&& 와 &, || 와 | 는 둘다 결과값이 같다
		 -&&는 첫째항이 거짓이면 두번째항은 계산안한다
		 -&는 첫째항이 거짓이더라도 두번째항을 계산한다(단축평가 : Short Circuit)
		 -산술 > 비교 > 논리연산자순으로 우선순위가 적용됨.
		 -논리 연산자를 사용한 식은 논리식
		 -비교 연산자와 많이 사용한다
 */
public class NolliOP {
  public static void main(String[] args) {
    int num1 = 15, num2 = 10;
    boolean bl = (num1 >= num2) && (num1 == num2);

    System.out.printf("(%d >= %d) && (%d == %d) 의 결과값 : %b%n", num1, num2, num1, num2, bl);
    System.out.println();
    System.out.printf(
        """
        (%1$d >= %2$d) && (%1$d == %2$d) 의 결과값 : %3$b%n
        """
        .formatted(num1, num2, bl)
    );

    bl = (10 % 3 > 6 - 2 * 2) && (10 < 6 * 2) || (5 * 3) != 10;
    System.out.printf("(10 %% 3 > 6 - 2 * 2) && (10 < 6 * 2) || (5 * 3) != 10 의 결과값 : %b%n", bl);
    bl = !true || true ^ false && true;
    System.out.println("bl = " + bl);

    //단축 평가(short circuit)
    Ref ref = null;

    //NullPointerException 에러
    //System.out.println(ref.data == 1004);

    //&연산 에서 왼쪽항이 거짓이지만 오른쪽항도 검증하므로 오른쪽항에서 에러 발생
    //System.out.println(ref != null & ref.data == 1004);

    //&&연산에서 왼쪽항이 거짓임으로 오른쪽항은 실행하지 않는다.
    System.out.println(ref != null && ref.data == 1004);
  }///main
}///class
///
//단축 평가에 사용할 클래스
class Ref {
  int data = 1004;

}
