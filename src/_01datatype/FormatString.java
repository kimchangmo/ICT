package _01datatype;
/*
	 	 <<Format String(형식 문자열)>>
	 	 출력 형식을 지정하기 위한 형식 문자열
		 %s나 %d등의 변환 지시어(Conversion Specifier)를
		 사용해서 원하는 출력 형식을 만들 수있다.
		 ※변환 지시어를 쓸 수는 메소드가 정해져 있다

		 주요 변환 지시어]
		 %d :정수값 출력시(byte/short/int/long)
		 %f :실수값 출력시(float/double)
		 %c:한 문자 출력시(char)
		 %b:boolean형 출력시
		 %s:문자열 출력시
		 %n:줄바꿈 (\r\n도 가능)
		 %%: %리터럴을 의미(%를 형식문자열이 아닌 그냥 문자로 인식)
 */
public class FormatString {
  public static void main(String[] args) {
    int kor = 99, eng = 80, math = 96;
    //double avg = (double)(kor + eng + math) / 3;
    double avg = (kor + eng + math) / 3.0;
    System.out.println("avg = " + avg);

    System.out.println("[형식 문자열 미사용]");
    System.out.println("국어 : " + kor + ", 영어 : " + eng + ", 수학 : " + math + ", 평균 : " + avg);
    System.out.println("[형식 문자열 사용]");
    // 형식문자열은 printf나 format메소드에서 사용
    // print나 println에서 사용시 일반 문자열로 처리됨.
    System.out.printf("국어 : %d, 영어 : %d, 수학 : %d, 평균 : %f %n", kor, eng, math, avg);
    System.out.printf("국어 : %d, 영어 : %d, 수학 : %d, 평균 : %.14f %n", kor, eng, math, avg);
    System.out.println();
    /*
		 <<형식 문자열에서 데이타 출력시 자릿수 지정>>

		 예] %숫자d
		 %4c : 한 문자를 출력하는 데 전체 자리수는 4
		 %5d: 정수 숫자를 출력하는 데 전체 자리수는 5
		 %6.2f%:실수를 출력하는데
		        소수점 둘째짜리까지만 출력하고
		        전체 자리수는 6(소수점 포함)
		 자릿수 지정시 값을 오른쪽부터 채운다(양수일때)
		 -를 붙이면 왼쪽부터 채운다
		 예]
		 printf(“%4d”,12);
		 _ _ 12
		 printf(“%-4d”,12);
		 12_ _
		 */
    System.out.println("[출력 자리수 미 지정]");
    System.out.printf("국어:%d,영어:%d,수학:%d,평균:%f %n", kor, eng, math, avg);
    System.out.println("[출력 자리수 지정(양수)]");
    System.out.printf("국어:%4d,영어:%4d,수학:%4d,평균:%7.2f %n", kor, eng, math, avg);
    System.out.println("[출력 자리수 지정(음수)]");
    System.out.printf("국어:%-4d,영어:%-4d,수학:%-4d,평균:%.2f %n", kor, eng, math, avg);
    System.out.println();

    //기타
    System.out.format("%c %b %.2f %s %n", '가', false, 3.14159, "문자열");
    //모든 값을 %s 로 출력해도 된다.
    System.out.format("%s %s %s %s %n", '가', false, 3.14159, "문자열");

    System.out.println("===================================");
    System.out.printf("%17s%n", "AI반 성적표");
    System.out.println("===================================");
    System.out.printf("%-11s%-12s%s%n", "Korean", "English", "Math");
    System.out.println("===================================");
    System.out.printf("%-11s%-12s%s%n", 100, 99, 78);
    System.out.printf("%-11s%-12s%s%n", kor, eng, math);
    System.out.println("===================================");

  }////main
}//////class
