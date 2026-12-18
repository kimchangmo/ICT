package _01datatype;

public class TypeCasting {
  public static void main(String[] args) {
    /*
			1]자동 형변환:
			작은 그릇의 데이타를->큰 그릇에 넣을때
		 	형변환이 자동으로 일어남
		 	즉 형변환 불 필요
		 	데이터 손실이 일어나지 않는 경우는 컴파일 에러가 안생기고
		 	자동으로 형변환이 일어난다.
		*/
    byte b1 = 97;
    short s1;
    s1 = b1;
    System.out.printf("b1은 %d, s1은 %d %n", b1, s1);
    char ch1 = 65; //65는 문자의 코드값. 즉, 'A' 와 같다.
    //char ch2 = b1; //예외(작은 그릇 -> 큰 그릇)
                     //b1은 변수이므로 음수가 저장될수도 있다.
                     //코드값(char형) 은 음수가 없으므로 불가.
    char ch2 = (char)b1;
    System.out.printf("ch2는 %c, b1은 %d %n", ch2, b1);
    System.out.println();


    /*
			2]강제적 형변환:
			큰 그릇의 데이타->작은 그릇의 담을때
			캐스팅 연산자를 사용:(자료형)
			-데이타 손실이 일어 날 수도 있다
		*/
    short s2 = 100;
    //byte b2 = s2; //X
    byte b2 = (byte)s2; //O
    System.out.printf("[데이터 미손실]%nb2는 %d%n", b2);
    s2 = 300;
    //b2 = s2; //X
    b2 = (byte)s2; //O
    System.out.printf("[데이터 손실]%nb2는 %d%n", b2);
  }//////main
}//////class
