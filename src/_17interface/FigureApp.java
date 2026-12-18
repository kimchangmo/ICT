package _17interface;

public class FigureApp {
  public static void main(String[] args) {
    //[이질화]
    Figure f = new Rectangle(10, 10);
    f.area(">> 사각형");
    //Drawable 혹은 Rectangle로 형변환(결과 동일)
    ((Drawable)f).draw("사각형");
    ((Rectangle)f).draw("사각형");

    f = new Triangle(10, 10);
    f.area(">> 삼각형");
    ((Drawable)f).draw("삼각형");
    ((Triangle)f).draw("삼각형");

    //[동질화]
    Circle c = new Circle(10);
    c.area(">> 원");
    c.draw("원");
  }
}
