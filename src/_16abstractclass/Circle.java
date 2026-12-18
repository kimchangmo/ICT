package _16abstractclass;

public class Circle extends Figure {
  public Circle(int radius) {
    super(radius);
  }

  @Override
  void area(String shapeName) {
    System.out.println(shapeName + "의 면적 : " + radius*radius*Math.PI);
  }

}
