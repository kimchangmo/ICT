package _16abstractclass;

public abstract class Figure {
  int width, height, radius;

  public Figure() {
    System.out.println("추상 클래스(Figure)의 기본 생성자");
  }

  //가로 세로 초기화용
  public Figure(int width, int height) {
    this.width = width;
    this.height = height;

    System.out.println("추상 클래스(Figure)의 인자 생성자 : width, height");
  }

  //반지름 초기화용
  public Figure(int radius) {
    this.radius = radius;

    System.out.println("추상 클래스(Figure)의 인자 생성자 : radius");
  }

  //[도형의 면적을 구하는 추상 메소드]
  //구현부는 미정의(도형마다 면적공식이 다르니까)
  abstract void area(String shapeName);

}///class
