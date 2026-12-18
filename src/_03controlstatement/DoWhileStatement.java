package _03controlstatement;

import java.io.IOException;
import java.util.Scanner;

/*
do ~ while() 문:반복문이다
반드시 한번은 실행하고 나서 반복하고자 하는 경우 사용

[초기식]
do {
명령문들;
[증감식]
} while(반복조건); //끝에 반드시 ; 붙여라

[무한루프]
do {

} while(true);

*/
public class DoWhileStatement {
  public static void main(String[] args) throws IOException {
    int sum = 0, increase = 1;

    do {
      sum += increase;
      increase++;
    } while (increase <= 10);

    System.out.println("1부터 10까지 누적값 : " + sum);
    System.out.println("=============================================================================");

    Scanner sc = new Scanner(System.in);
    int kor, eng, math, exitCode;
    /*do {
      //점수 입력받기
      System.out.println("국어 점수 : ");
      kor = sc.nextInt();
      System.out.println("영어 점수 : ");
      eng = sc.nextInt();
      System.out.println("수학 점수 : ");
      math = sc.nextInt();

      //학점 출력
      int avg = (kor + eng + math) / 30;

      switch (avg) {
        case 10, 9 -> System.out.println("A학점");
        case 8 -> System.out.println("B학점");
        case 7 -> System.out.println("C학점");
        case 6 -> System.out.println("D학점");
        default -> System.out.println("F학점");
      }

      //추가 입력 여부 확인
      System.out.println("""
          계속 입력시 아무키나 누르세요.
          종료하려면 'x' 나 'X'.
          """);
      //사용자 입력
      exitCode = System.in.read();
    } while (!(exitCode == 'x' || exitCode == 'X'));*/

    //위의 do~while문 -> while문으로 구현
    while(true) {
      //점수 입력받기
      System.out.println("국어 점수 : ");
      kor = sc.nextInt();
      System.out.println("영어 점수 : ");
      eng = sc.nextInt();
      System.out.println("수학 점수 : ");
      math = sc.nextInt();

      //학점 출력
      int avg = (kor + eng + math) / 30;

      switch (avg) {
        case 10, 9 -> System.out.println("A학점");
        case 8 -> System.out.println("B학점");
        case 7 -> System.out.println("C학점");
        case 6 -> System.out.println("D학점");
        default -> System.out.println("F학점");
      }
      //추가 입력 여부 확인
      System.out.println("""
            계속 입력시 아무키나 누르세요.
            종료하려면 'x' 나 'X'.
            """);
      //사용자 입력
      exitCode = System.in.read();
      if (exitCode == 'x' || exitCode == 'X') {
        break;
      }
    }
  }///main
}///class
