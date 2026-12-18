package _05method;
  //메소드 형식 3: 매개변수는 있고 반환값은 없는 경우
	/*
	접근지정자 [modifier] void 메소드명(매개변수들(parameter)){

		처리할 일;

	}
	메소드에서 필요한 값을 매개변수를 통해서 받고
	그 값으로 일을 처리한 후 결과값을
	바로 출력하고자 할때 주로 사용
	*/
public class MethodShape03 {
  //메소드 선언 : "start" 부터 "end" 까지 누적합 구하는 메소드
  private static void printCumulativeSum(int start, int end) {
    int sum = 0;
    for (int i = start; i <= end; i++) {
      sum += i;
    }
    System.out.printf("%s 부터 %s 까지 누적합 = %s%n", start, end, sum);
  }

  /*
     문] 숫자 두개를 매개변수로 입력 받아서 즉 시작단 과 끝단을
     매개변수에 입력받아 해당 구구단을 출력하는 메소드를 정의하고
     main메소드에서 호출하여라.
  */
  static void printTimesTables(int start, int end) {
    int result = 0;

    while (start <= end) {
      for (int i = 1; i < 10; i++) {
        result = start * i;
        System.out.printf("%s X %s = %-3s ", start, i, result);
      }
      System.out.println();
      start++;
    }
  }
  /*문] 국/영/수 세 과목의 점수를 매개변수로 전달받아
	 평균을 구하고 학점을 출력하는 메소드를 정의해라
	 그리고 main 메소드에서 호출하여 결과를 확인해라.*/
  static void printGrade(int kor, int eng, int math) {
    double avg = 0;
    avg = (kor + eng + math) / 3.0;
    System.out.printf("평균 : %.2f / ", avg);
    avg = avg / 10;

    switch ((int) (avg)) {
      case 10,9 ->
        System.out.println("A학점");
      case 8 ->
        System.out.println("B학점");
      case 7 ->
        System.out.println("C학점");
      case 6 ->
        System.out.println("D학점");
      default ->
        System.out.println("F학점");
    }
  }

  public static void main(String[] args) {
    //메소드 호출
    int start = 1;
    int end = 1000;

    printCumulativeSum(start, end);
    printCumulativeSum(10, 100);
    printTimesTables(2, 16);
    printGrade(99, 99, 99);

    //문]위에 정의한 printGrade()메소드를 호출하여
    //2차원 배열 score에 저장된 5명의 학생의
    //학점을 출력하여라.
    int score[][] = {
        {97,99,67},
        {88,99,78},
        {100,67,90},
        {77,56,100},
        {50,60,90}
    };

    for(int i = 0; i < score.length; i++) {
      System.out.printf("%s번째 학생의 성적 = ", i+1);
      printGrade(score[i][0], score[i][1], score[i][2]);
    }
  }///main
}///class
