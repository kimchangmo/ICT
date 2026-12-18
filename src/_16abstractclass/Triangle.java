package _16abstractclass;

public class Triangle extends Figure {
  //[가로 세로 초기화]
  public Triangle(int width, int height) {
    super(width, height);
    System.out.println("Triangle 인자 생성자");
  }

  //추상메소드 구현
  @Override
  void area(String shapeName) {
    System.out.println(shapeName + "의 면적 : " + (width*height)/2);
  }

} ///class
