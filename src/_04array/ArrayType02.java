package _04array;

import java.util.Arrays;

public class ArrayType02 {
  public static void main(String[] args) {
    //2차원 배열 : 1치원 배열이 수직으로 쌓인 것
    //1]배열선언
    //스택 영역에 주소를 저장할 수 있는 arrNum 이라는 이름의 메모리 생성됨
    int arrNum[][];
    //2]메모리 할당
    //heap영역에 메모리 할당
    //[] : 앞의 [] 행, 뒤의 [] 열을 나타냄
    arrNum = new int[2][3];
    System.out.println("arrNum = " + Arrays.deepToString(arrNum));

    for (int i = 0; i < 2; i++) {
      for (int j = 0; j < 3; j++) {
        System.out.printf("arrNum[%s][%s] : %-2s", i, j, arrNum[i][j]);
      }
      System.out.println();
    }

    //3]초기화
    arrNum[0][0] = 1;
    arrNum[0][1] = 2;
    arrNum[0][2] = 3;
    arrNum[1][0] = 4;
    arrNum[1][1] = 5;
    arrNum[1][2] = 6;
    System.out.println("[초기화 후]");
    for (int i = 0; i < 2; i++) {
      for (int j = 0; j < 3; j++) {
        System.out.printf("arrNum[%s][%s] : %-2s", i, j, arrNum[i][j]);
      }
      System.out.println();
    }
    //※자바는 행마다 열의 수가 다를 수 있다
    /*
		 2차원 배열에서 행의 수는 배열명.length
		 열의 수는 배열명[행인덱스].length
		*/
    System.out.println("2차원배열 행의 수 : " + arrNum.length);
    System.out.println("2차원배열 0행의 열의 수 : " + arrNum[0].length);
    System.out.println("2차원배열 1행의 열의 수 : " + arrNum[1].length);

    for (int i = 0; i < arrNum.length; i++) {
      for (int j = 0; j < arrNum[i].length; j++) {
        System.out.printf("arrNum[%s][%s] : %-2s", i, j, arrNum[i][j]);
      }
      System.out.println();
    }

    //4열의 수를 행마다 다르게 할당하기
    //※열을 동적으로 할당하기 위해 열의 수 미지정
    int dynamic[][] = new int[2][];
    System.out.println("dynamic = " + dynamic);
    System.out.println("dynamic[0] = " + dynamic[0]); //null 1차원의 주소가 없다
    dynamic[0] = new int[3]; //0행을 3열로 구성
    dynamic[1] = new int[1]; //1행을 1열로 구성
    System.out.println("0행의 열의 수 : " + dynamic[0].length);
    System.out.println("1행의 열의 수 : " + dynamic[1].length);

    for (int i = 0; i < dynamic.length; i++) {
      for (int j = 0; j < dynamic[i].length; j++) {
        System.out.printf("dynamic[%s][%s] : %-2s", i, j, dynamic[i][j]);
      }
      System.out.println();
    }
    //초기화
    for (int i = 0; i < dynamic.length; i++) {
      for (int j = 0; j < dynamic[i].length; j++) {
        dynamic[i][j] = i + j;
      }
    }
    for (int i = 0; i < dynamic.length; i++) {
      for (int j = 0; j < dynamic[i].length; j++) {
        System.out.printf("dynamic[%s][%s] : %-2s", i, j, dynamic[i][j]);
      }
      System.out.println();
    }

    //5]2차원 배열 선언과 동시에 초기화
    //바깥 {}는 초기화를 위한 중괄호(초기화자)
    //바깥 {}안의 {}의 수가 행의 수를 의미
    //안쪽 {}안의 값의 수가 열의 수를 의미
    int arrInt[][] = {{1, 2}, {3, 4, 5}, {6}};
    //=
    //int arrInt[][] = new int[][]{{1, 2}, {3, 4, 5}, {6}};
    System.out.println("[초기화자 사용]");
    for (int i = 0; i < arrInt.length; i++) {
      for (int j = 0; j < arrInt[i].length; j++) {
        System.out.printf("arrInt[%s][%s] : %-2s", i, j, arrInt[i][j]);
      }
      System.out.println();
    }

    /*
		 1 9 9 9 9
		 9 1 9 9 9
		 9 9 1 9 9
		 9 9 9 1 9
	  */
    //문1]2차원 배열 선언과 동시에 메모리를 할당해라.
    int arrInt2[][] = new int[4][5];

    //문2]위의 값을 문1]번에서 선언한 배열에 저장해라.
    for (int i = 0; i < arrInt2.length; i++) {
      for (int j = 0; j < arrInt2[i].length; j++) {
        if (i == j) {
          arrInt2[i][j] = 1;
        } else {
          arrInt2[i][j] = 9;
        }
      }
    }
    //문3]2차원 배열에 저장된 값을 위 모양대로 출력하여라.
    for (int i = 0; i < arrInt2.length; i++) {
      for (int j = 0; j < arrInt2[i].length; j++) {
        System.out.printf("%-2s", arrInt2[i][j]);
      }
      System.out.println();
    }
  }///main
}///class
