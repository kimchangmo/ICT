package _02operator;

public class HalDangOP {
  public static void main(String[] args) {
    int num1, num2; //변수 선언
    //int형 상수 를 num1에 할당
    num1 = 100; //대입 연산자로 초기화
    //num1에 저장된 값을 num2에 할당
    num2 = num1;
    //할당(대입) 연산자 왼쪽에는 항상 변수가 와야 한다.
    //100 = num1; //X

    //<<축약 표현>>
    //※산술 연산자에만 적용
    num1 += 10; //num1 = num1 + 10 과 같다
    System.out.printf("num1 : %d, num2 : %d%n", num1, num2);

    //항상 대입연산자 오른쪽 식이 먼저 실행된다
    num2 *= 2 + 10;
    System.out.printf("num1 : %d, num2 : %d%n", num1, num2);
    System.out.println();

    /*
		<<증감연산자(단항 연산자)>>

		++(증가 연산자),--(감소연산자)
		++는 자기 자신을 1 증가 시킨다
		--는 자기 자신을 1 감소 시킨다

		다른 연산자와 같이 사용하지 않고 단독으로 쓰일때는
		항이 증감연산자 앞에 붙거나 뒤에 붙거나
		결과는 같다

		하지만 다른 연산자와 결합 할때는
		++(--)변수:
		먼저 자신을 증감 시킨다
		변수++(--):
		다른 연산을 수행한 후 자신을 증감시킨다
	  */

    //<단독으로 사용시 예시>
    int num3 = 10;
    //num3++;
    ++num3;
    System.out.println("num3 = " + num3);
    System.out.println();

    //<다른 연산과 함께 사용시 예시>
    int num4 = 10;
    //후위연산 : 다른 연산( '=' 포함) 을 먼저 수행한후 마지막에 자신을 증감시킴.
    int result = num3 + num4++;
    System.out.printf("num4 : %d, result : %d%n", num4, result);

    //전위연산 : 자기자신을 먼저 1 증가 혹은 감소 후 다른 연산을 수행함.
    num4 = 10;
    result = num3 + ++num4;
    System.out.printf("num4 : %d, result : %d%n", num4, result);
  }///main
}///class
