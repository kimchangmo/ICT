package _03controlstatement;

import java.io.IOException;

//while문:반복 횟수가 정해져 있지 않을때 주로 사용하는 반복문
//형식:
/*
  [초기식;]
  while(반복조건) {
    반복조건이 참일때 실행할 명령문들;
    [증감식;]
  }

  [무한루프 처리]
  while(true) {
    실행할 명령문들;
  }
*/
public class WhileStatement {
  public static void main(String[] args) throws IOException {
    //1부터 10까지 누적합
    int sum = 0;
    int i = 1;

    while (i <= 10) {
      sum += i;
      i++;
    }
    System.out.println("1부터 10까지 누적합 : " + sum);
    System.out.println("while문이 끝난 후 i : " + i);
    System.out.println("=============================================================================");

    /*
		 문]1부터 1000까지 숫자중 3의 배수 이거나 5의 배수인
		 숫자의 합을 구해라
		 단,3과5의 공배수는 제외시켜라(while문 사용)
	  */
    sum = 0;
    i = 1;

    while (i <= 1000) {
      if (i % 3 == 0 ^ i % 5 == 0) {
        sum += i;
        i++;
      } else {
        i++;
      }
    }
    System.out.println("1부터 1000까지 숫자중 3의 배수 이거나 5의 배수인 숫자의 합 : " + sum);
    System.out.println("while문이 끝난 후 i : " + i);
    System.out.println("=============================================================================");

    System.out.println("문자열을 입력하세요 :");

    while (true) {
      char word = (char)System.in.read();

      System.out.printf("%c", word);
      if (word == '\n') {
        break;
      }
    }
    System.out.println("=============================================================================");
    int j = 0;

    while (j < 5) {
      int k = 0;
      while (k <= j) {
        System.out.printf("%3s", '*');
        k++;
      }
      j++;
      System.out.println();
    }
    System.out.println("=============================================================================");
    /*
		 문]아래 형식대로 구구단을 출력
			2 * 1 = 2 3 * 1 = 3 4 * 1 = 4........9 * 1 = 9
			2 * 2 = 4 3 * 2 = 6 4 * 2 = 8........9 * 2 = 18
			..
			..
			2 * 9 = 18 3 * 9 = 27 4 * 9 = 36.......9 * 9 = 81

			while문으로...
	  */
    j = 1;
    while (j <= 9) {
      int k = 2;
      while (k <= 9) {
        System.out.printf("%s X %s = %-5s", k, j, k*j);
        k++;
      }
      j++;
      System.out.println();
    }
    System.out.println("=============================================================================");

    while (true) {
      System.out.println("무한 루프");
      break;
    }
    //Unreachable statement 오류 체크
    System.out.println("프로그램 종료");
  }///main
}///class
