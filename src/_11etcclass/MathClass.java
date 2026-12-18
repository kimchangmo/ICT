package _11etcclass;

import java.util.Random;

public class MathClass {
  public static void main(String[] args) {
    //Math math = new Math(); //[x] Math 클래스는 생성자가 private이므로 객체 생성 불가

    /* Math클래스의 주요 메소드 */
    //절대값 : static 반환타입 abs(매개변수):
    //                반환타입은 매개변수의 타입에 따라 결정됨.
    float f = -3.14f;
    double d = -100.9;
    int num = 100;

    System.out.println("[abs()메소드]");
    System.out.println("Math.abs(f) = " + Math.abs(f));
    System.out.println("Math.abs(d) = " + Math.abs(d));
    System.out.println("Math.abs(num) = " + Math.abs(num));

    //올림값 : static double ceil(double a)
    //소수점에서 큰 수로 가장 가까운 정수를 찾는다.
    //3.4 -> 4, 3.9 -> 4, -3.4 -> -3
    System.out.println("[ceil()메소드]");
    System.out.println("Math.ceil(3.4) = " + Math.ceil(3.4)); //4.0
    System.out.println("Math.ceil(3.9) = " + Math.ceil(3.9)); //4.0
    System.out.println("Math.ceil(-3.4) = " + Math.ceil(-3.4)); //-3.0

    //내림값 : static double floor(double a)
    //소수점에서 작은 수로 가장 가까운 정수를 찾는다.
    //3.4 -> 3, -3.4 -> -4, 3.9 -> 3]
    System.out.println("[floor()메소드]");
    System.out.println("Math.floor(3.4) = " + Math.floor(3.4)); //3.0
    System.out.println("Math.floor(3.9) = " + Math.floor(3.9)); //3.0
    System.out.println("Math.floor(-3.4) = " + Math.floor(-3.4)); //-4.0

    //반올림:무조건 소수점 첫째자리에서 반올림
    //static long round(double a)
    //static int round(float a)
    System.out.println("[round()메소드]");
    System.out.println("Math.round(3.4) = " + Math.round(3.49)); //3
    System.out.println("Math.round(3.5) = " + Math.round(3.51)); //4
    System.out.println("Math.round(-3.4) = " + Math.round(-3.4)); //-3
    System.out.println("Math.round(-3.5) = " + Math.round(-3.5)); //-3
    System.out.println("Math.round(-3.5) = " + Math.round(-3.6)); //-4

    //지수: static double pow(double a, double b)
    //      a의 b승을 의미
    // pow(2,3) : 2의 3승 ->2 * 2* 2
    System.out.println("[pow()메소드]");
    System.out.println("Math.pow(2,3) = " + Math.pow(2, 3)); //8.0
    System.out.println("Math.pow(3,2) = " + Math.pow(3, 3)); //27.0
    System.out.println("Math.pow(2,0) = " + Math.pow(2, 0)); //1.0
    System.out.println("Math.pow(2,-2) = " + Math.pow(2, -2)); //0.25
    //Math.random()과 같은 기능을 제공해주는 Random클래스
    //5부터 10까지 랜덤하게 발생
    //(int)(Math.random()*(차이값+1))+시작값
    // =
    //Random클래스의 인스턴스변수.nextInt(차이값+1)+시작값
    Random rand = new Random();
    System.out.println("[Random클래스]");
    System.out.println("5~10까지 랜덤한 정수 발생");
    System.out.println(rand.nextInt(6) + 5); //5~10까지 랜덤한 정수 발생
    //seed:난수를 발생시키는 알고리즘이 사용하는 씨앗값
    //seed값 설정:동일한 패턴(고정된)의 난수를 발생시킨다
    rand.setSeed(42); //보통 42를 많이씀
    for (int i = 0; i < 10; i++) {
      int random = rand.nextInt(10) + 1;
      System.out.printf("%-3d ", random);
    }




  }///main
}///class
