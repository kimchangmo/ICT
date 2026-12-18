package _17interface;

public class Circle extends FigureData implements Figure, Drawable {

  public Circle(int radius) {
    super(radius);
  }

  @Override
  public void draw(String shapeName) {
    System.out.println(shapeName + "을 1개의 선으로 그리다");
  }

  @Override
  public void area(String shapeName) {
    System.out.println(String.format("%s의 면적 : %s", shapeName, radius * radius * Math.PI));
  }
}
