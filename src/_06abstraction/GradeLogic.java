package _06abstraction;

import java.util.Scanner;

/*
GradeRecord[] 배열에 저장된 성적을 처리하는 로직을 추상화 하자
멤버변수(필드)]:학생수,
			          메시지 표시용 String[] 배열
                성적 저장용 GradeRecord[] 배열(배열 크기는 학생수 만큼)

멤버 메소드]:
		   1]학생수를 설정하는 메소드
       2]이름 및 점수를 입력받고 총점 및 평균을 구하는 메소드
       3]오름차순으로 등수를 구하는 메소드
       4]결과를 출력하는 메소드
*/
public class GradeLogic {
  int studentCount;
  String titleOfMessage[] = new String[]{"국어", "영어", "수학"};
  GradeRecord records[];

  Scanner sc = new Scanner(System.in);

  //[멤버 메소드]

  //1]학생수를 설정하는 메소드
  /*
		매개변수:없음
		반환타입:void
	*/
  void setStudentCount() {
    System.out.println("✨학생수를 입력하세요.✨");
    studentCount = Integer.parseInt(sc.nextLine());
    //학생수 만큼 배열 생성
    records = new GradeRecord[studentCount];
  }

  //2]이름 및 점수를 입력받고 총점 및 평균을 구하는 메소드
  void setNameAndJumsu() {
    Scanner sc = new Scanner(System.in);
    //학생 수만큼 이름 및 점수 입력
    for (int i = 0; i < records.length; i++) {
      //배열 길이만큼 배열마다 메모리 생성
      records[i] = new GradeRecord();

      //이름 입력
      System.out.printf("✨%s 번째 학생의 이름을 입력✨%n", i+1);
      records[i].name = sc.nextLine();

      //점수 입력
      //for (int j = 0; j < records[i].jumsu.length; j++) {
      // = (동일하다)
      for (int j = 0; j < GradeRecord.SUBJECTS; j++) {
        System.out.printf("✨%s 점수 입력✨%n", titleOfMessage[j]);
        records[i].jumsu[j] = Integer.parseInt(sc.nextLine());
      }
    }//이름, 점수 입력 끝

    //총점 및 평균 구하기
    for (int j = 0; j < records.length; j++) {
      records[j].total = records[j].jumsu[0] + records[j].jumsu[1] + records[j].jumsu[2];
      records[j].avg = (double) records[j].total / records[j].jumsu.length;
    }
  }

  //3]오름차순으로 등수를 구하는 메소드
  void setSortRank() {
    //등수 입력
    for (int i = 0; i < records.length; i++) {
      records[i].rank = 1;
      for (int j = 0; j < records.length; j++) {
        if (records[i].total < records[j].total) {
          records[i].rank++;
        }
      }
    }

    //등수별 오름차순 정리
    for (int i = 0; i < records.length-1; i++) {
      for (int j = i+1; j < records.length; j++) {
        if (records[i].rank > records[j].rank) {
          GradeRecord temp = records[i];
          records[i] = records[j];
          records[j] = temp;
        }
      }
    }
  }

  //4]결과를 출력하는 메소드
  void printGrade() {
    setSortRank();

    System.out.println("==============================================");
    System.out.printf("%-10s%-5s%-5s%-5s%-5s%-8s%s%n","NAME","KOR","ENG","MATH","SUM","AVG","RANK");
    System.out.println("==============================================");
    for (int j = 0; j < records.length; j++) {
      System.out.printf("%-10s", records[j].name);
      for (int i = 0; i < GradeRecord.SUBJECTS; i++) {
        System.out.printf("%-5s", records[j].jumsu[i]);
      }
      System.out.printf("%-5s%-8.2f%s%n", records[j].total, records[j].avg, records[j].rank);
    }
  }
}///class
