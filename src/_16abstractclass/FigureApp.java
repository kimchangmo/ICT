package _16abstractclass;

public class FigureApp {
  public static void main(String[] args) {
    Figure f = new Rectangle(10, 10);
    f.area("사각형");

    f = new Triangle(10, 10);
    f.area("삼각형");

    f = new Circle(10);
    f.area("원");

  }///main
}///class
