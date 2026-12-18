package _05method;

public class CallByRefExample {

  static void setTotalAvg(double scores[][]) {
    for (int i = 0; i < scores.length; i++) {
      for (int j = 0; j < scores[i].length-2; j++) {
        //총점 합산
        scores[i][3] += scores[i][j];
      }
      scores[i][4] = scores[i][3] / 3.0;
    }
  }

  static void print(double scores[][]) {
    String[] titles = {"국어", "영어", "수학", "총점", "평균"};

    for (int i = 0; i < scores.length; i++) {
      System.out.printf("[%s번째 학생의 성적]%n", i);

      for (int j = 0; j < scores[i].length; j++) {
        System.out.printf(j <= 3 ? "%s : %-4.0f" : "%s : %.2f", titles[j], scores[i][j]);
      }

      System.out.println();
    }
  }

  public static void main(String[] args) {
    double scores[][] = {
    {97,87,88,0,0},
    {67,85,89,0,0},
    {45,100,99,0,0}
    };

    //총점 및 평균을 설정하는 메소드 호출
    setTotalAvg(scores);
    //출력
    print(scores);
  } ///main
}///class
