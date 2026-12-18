package _05method;

import java.util.Scanner;

//메소드 형식 4:매개변수도 있고 반환값도 있는 경우
/*
접근지정자 [modifier] 반환타입 메소드명(매개변수들){
  처리할 일;
  return 결과값;
}
가장 활용 빈도가 높은 메소드 형태]
*/
public class MethodShape04 {
  /*인원 수를 매개변수로 전달받아
  인원 수만큼 나이를 사용자로부터 입력받고
  그 나이의 평균을 반환하는 메소드 정의*/
  static double getAverageOfAge(int countOfPerson) {
    Scanner sc = new Scanner(System.in);
    int totalOfAge = 0;

    for (int i = 1; i <= countOfPerson; i++) {
      System.out.println(i + "번째 사람의 나이를 입력하세요.");
      totalOfAge += sc.nextInt();
    }

    return (double)totalOfAge / countOfPerson;
  }///getAverageOfAge
  /*
	 문] 메소드 안에서 여러 개의 숫자를 입력 받아서 그 중에
	 최대값을 구하는 메소드를 정의하자
	 단, 숫자의 갯수는 매개변수로 전달받고
	 숫자의 갯수 만큼 사용자로부터 숫자를
	 입력(Scanner)받아 최대값을 구해 그 최대값을 반환하는 메소드 이다.
	 그리고 main에서 호출하여 최대값을 출력하여라.
	*/
  static int getMaxNum(int numberCount) {
    Scanner sc = new Scanner(System.in);
    int maxNum = 0;

    for(int i = 1; i <= numberCount; i++) {
      System.out.println(i + "번째 숫자를 입력하세요.");
      int myNum = sc.nextInt();

      if(maxNum < myNum || i == 1) {
        maxNum = myNum;
      }
    }

    return maxNum;
  }///getMaxNum
  /*
  문]
  매개변수로 두 숫자와 연산자(+,-,*,/)를
	전달 받아서 그 결과값을 반환하는 메소드를 정의해라
	그리고 main메소드에서 호출하여
	그 결과값을 확인 하여라.반환 타입은 int형
	*/
  static int getOperations(int fnum, int snum, char operator) {
    int result = 0;

    switch (operator) {
      case '+' -> {
        System.out.printf("%s + %s ", fnum, snum);
        result = fnum + snum;
      }
      case '-' -> {
        System.out.printf("%s - %s ", fnum, snum);
        result = fnum - snum;
      }
      case '*' -> {
        System.out.printf("%s * %s ", fnum, snum);
        result = fnum * snum;
      }
      case '/' -> {
        if (snum == 0) {
          System.out.println("0 으로는 나눌수 없습니다.");
        } else {
          System.out.printf("%s / %s ", fnum, snum);
          result = fnum / snum;
        }
      }
      default -> System.out.println("잘못된 연산자 입니다.");
    }
    return result;
  }

  public static void main(String[] args) {
    //System.out.printf("나이 평균 : %.2f%n", getAverageOfAge(3));

    //int numberCount = 3;
    //System.out.printf("%s 개의 숫자 중 최대값 : %s%n", numberCount, getMaxNum(numberCount));

    System.out.println("연산 결과 = " + getOperations(9,0,'/'));
  }///main
}///class
