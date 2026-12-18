package _03controlstatement;
/*
for문: 어떤 명령문들을 반복하고자 할때 사용하는 제어문

형식:

반복순서:
초기식->반복 조건->참인경우 for문 안으로(거짓인 경우
for문을 빠져 나감)->증감식->반복조건->참인 경우 for문 안으로
->증감식->반복조건->......



for(초기식 ; 반복조건(조건식) ; 증감식) {

반복 조건이 참일때 실행할 명령문들;

}

반복조건이 없거나 조건대신에 true를
지정하면 무조건 무한 루프
예]
for(;;) {

}

for(;true;) {

}

-for문은 반복횟수가 정해진 경우 주로 사용한다.
반대로 반복횟수를 모를 경우에는 while문을 주로 사용한다.
*/
public class ForStatement {
  public static void main(String[] args) {
    int num = 0;

    for (int i = 1; i <= 10; i++) {
      num += i;
    }
    System.out.println("num = " + num);

    int i = 5;
    for (; i < 10; i++) {

    }
    System.out.println("for문이 끝난 후 i : " + i);

    //1부터 10까지 숫자중 2의 배수의 합
    num = 0;
    for (i = 0; i <= 10; i += 2) {
      num += i;
    }
    System.out.println("방법1] 1부터 10까지 2의배수 누적합 : " + num);

    num = 0;
    //방법2] 1부터 시작해서 1씩 증가, 2의 배수일때만 누적
    for (i = 1; i <= 10; i++) {
      if (i % 2 == 0) {
        num += i;
      }
    }
    System.out.println("방법2] 1부터 10까지 2의배수 누적합 : " + num);

    for (int j = 10; j > 0; j--); {
      System.out.println("안녕 세상아");
    }

    /*
		문] 1부터 100까지 숫자중 3의 배수 이거나 5의 배수인
		 숫자의 합을 구해라
		 단,3과5의 공배수인 경우,누적합에 단 한번만 포함시켜라.
		 3+5+6+9+10+12+15+18+20+21+24+25+27+30......
		*/
    num = 0;
    for (int j = 1; j <= 100; j++) {
      if (j % 3 == 0 || j % 5 == 0) {
        num += j;
      }
    }
    System.out.println("1부터 100까지 숫자중 3의 배수 이거나 5의 배수인 숫자의 합 : " + num);

    /*
		 문]1부터 100까지 숫자중 3의 배수 이거나 5의 배수인
		 숫자의 합을 구해라
		 단,3과5의 공배수(15의 배수)는 제외시켜라
		 즉 15,30,45,60..은 제외
		 3+5+6+9+10+12+18+20+....
	  */
    num = 0;
    for (int j = 1; j <= 100; j++) {
      if (j % 15 != 0 && (j % 3 == 0 || j % 5 == 0)) {
        num += j;
      }
    }
    System.out.println("방법1] 1부터 100까지 숫자중 3의 배수 이거나 5의 배수인 숫자의 합(공배수는 제외) : " + num);

    //XOR 연산 사용
    num = 0;
    for (int j = 1; j <= 100; j++) {
      if (j % 3 == 0 ^ j % 5 == 0) {
        num += j;
      }
    }
    System.out.println("방법2] 1부터 100까지 숫자중 3의 배수 이거나 5의 배수인 숫자의 합(공배수는 제외) : " + num);

    /*
		이중(중첩) for문 :for문 안의 for문
		이중 for문에서 바깥 for문은 행(Row)을 만들고
		안쪽 for문은 열(Column)을 구성하는 셀(Cell) 만든다
		*/
    int repeatCount = 1;

    for (int j = 0; j < 3; j++) {
      System.out.printf("[j가 %d 일때] %n", j);
      for (int k = 1; k <= 3; k++) {
        System.out.printf("[k는 %d, 반복횟수 : %d] ", k, repeatCount++);
      }
      System.out.println();
    }

    /*
		 0 0 0 1 (1,4)
		 0 0 1 0 (2,3)
		 0 1 0 0 (3,2)
		 1 0 0 0 (4,1)처럼 출력해 보자
		*/

    for (int j = 1; j <= 5; j++) {
      for (int k = 1; k <= 5; k++) {
        if (k + j == 6) {
          System.out.printf("%d ", 1);
        } else {
          System.out.printf("%d ", 0);
        }
      }
      System.out.println();
    }
    System.out.println("=========================");

    //방법2] 모든 정방행렬에 적용됨
    num = 10;

    for (int j = 1; j <= num; j++) {
      for (int k = num; k >= 1; k--) {
        if (k == j) {
          System.out.printf("%2s", '*');
        } else {
          System.out.printf("%2d", 0);
        }
      }
      System.out.println();
    }
    System.out.println("=========================");

    //문제
    /*
      *
      * *
      * * *
      * * * *
      * * * * * 를 출력하여라 (이중 for문 이용)
    */
    for (int j = 0; j < 5; j++) {
      for (int k = 0; k < 5; k++) {
        if (k <= j) {
          System.out.printf("%3s", '*');
        }
      }
      System.out.println();
    }
    System.out.println("=========================");

    for (int j = 0; j < 5; j++) {
      for (int k = 0; k <= j; k++) {
        System.out.printf("%3s", '*');
      }
      System.out.println();
    }
    System.out.println("=========================");

    for (int j = 1; j <= 9; j++) {
      for (int k = 2; k <= 9; k++) {
        System.out.printf("%s X %s = %-5s", k, j, k*j);
      }
      System.out.println();
    }
    System.out.println("=========================");

    for (;;) {
      System.out.println("무한 루프");
      break;
    }
    //도달할수 있는 명령어인지 확인
    System.out.println("프로그램 종료");

  }///main
}///class
