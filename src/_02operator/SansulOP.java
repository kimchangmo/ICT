package _02operator;

public class SansulOP {
  public static void main(String[] args) {
    /*
		-산술 연산자(이항 연산자)의 결과는 다양하다
		-산술 연산자내 에서의 연산 우선순위
		(*,%,/) > (+,-)
		-우선 순위가 같은 경우 왼쪽에서 오른쪽으로 연산한다
		-산술 연산자를 써서 식을 만들면 산술식
		*/
    double num = 24, num1 = 5, sum;

    sum = num / num1;
    System.out.println("몫(/) sum = " + sum);
    sum = num % num1;
    System.out.println("나머지(%) sum = " + sum);
    System.out.println();

    int result = 3 * 2 + 5 % 2 - 6 / 3 * 5;
    //System.out.printf("3 * 2 + 5 % 2 - 6 / 3 * 5 = %d", result); //X
    System.out.printf("3 * 2 + 5 %% 2 - 6 / 3 * 5 = %d", result);
  }/////main
}/////class
