package _06abstraction;

public class GradeRecord {
  /*
  학생 한 명의
  이름/국,영,수 점수/총점/평균/등수 데이터를 저장하는 자료형(클래스) 의
  성적 정보를 저장하는 자료구조를 추상화 하자
 */
  //멤버 상수
  public static final int SUBJECTS = 3; //과목 수
  //멤버 변수
  String name; //이름
  int jumsu[] = new int[SUBJECTS]; //국영수 점수
  int total; //총점
  double avg; //평균
  int rank; //등수
}///class
