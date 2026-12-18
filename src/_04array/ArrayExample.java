package _04array;

import java.util.Scanner;

public class ArrayExample {
  public static void main(String[] args) {
    /*
		 1] 학생수를 사용자로부터 입력받자
		 -Scanner클래스 사용
		 2] 입력받은 학생 수만큼 국영수 점수 및 총점를 저장할수 있는
		 int형 배열을 선언하고 메모리를 할당해라
		 3] 학생 수만큼 각 학생의 국영수 점수를 입력받아
		 2]에서 생성한 배열에 저장해라.
		 -Scanner클래스 사용
		 4] 각 학생의 국영수 점수 및 총점 그리고 평균을 출력하여라.
		*/
    //1]
    Scanner sc = new Scanner(System.in);
    //과목 입력시 사용자 메시지용
    String subjects[] = {"국어", "영어", "수학"};
    System.out.println("학생수 입력");
    int countOfStudent;
    countOfStudent = sc.nextInt();
    //2]
    int studentGrade[][] = new int[countOfStudent][subjects.length+1];
    //3]
    for (int i = 0; i < countOfStudent; i++) {
      System.out.printf(">>%s번째 학생 점수 입력%n", i+1);
      //i+1번째 학생의 각 과목별 점수 입력 받기
      for (int j = 0; j < subjects.length; j++) {
        System.out.printf("%s 점수 입력%n", subjects[j]);
        studentGrade[i][j] = sc.nextInt();
        //총점 누적
        studentGrade[i][subjects.length] += studentGrade[i][j];
      }
    }
    //System.out.println(Arrays.deepToString(studentGrade));
    //4]
    for (int i = 0; i < countOfStudent; i++) {
      System.out.println("===============================================================");
      System.out.printf("[%s]번째 학생의 성적%n", i+1);
      System.out.println("===============================================================");
      for (int j = 0; j < subjects.length; j++) {
        System.out.printf("%s : %s, ", subjects[j], studentGrade[i][j]);
      }
      //총점, 평균 출력
      System.out.printf("총점 : %s, 평균 : %.2f%n",
          studentGrade[i][subjects.length],
          (double)studentGrade[i][subjects.length] / subjects.length
      );
    }
  }///main
}///class
