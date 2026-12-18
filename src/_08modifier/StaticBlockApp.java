package _08modifier;

public class StaticBlockApp {
  public static void main(String[] args) {
    System.out.println("StaticBlockApp의 메인 메소드");
    //StaticBlock 인스턴스화
    //※static블락이 생성자보다 먼저 실행된다
    //즉, 생성자의 코드보다 먼저 실행해야 할 코드는 STATIC블락안에
    //위치 시킨다
    new StaticBlock();
  }///main
}///class
