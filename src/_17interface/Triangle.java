package _17interface;

public class Triangle extends FigureData implements Figure, Drawable {
  public Triangle(int width, int height) {
    super(width, height);
  }

  @Override
  public void draw(String shapeName) {
    System.out.println(shapeName + "을 3개의 선으로 그리다");
  }

  @Override
  public void area(String shapeName) {
    System.out.println(String.format("%s의 면적 : %s", shapeName, (width * height) / 2));
  }

}
