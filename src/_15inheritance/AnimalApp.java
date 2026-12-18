package _15inheritance;

public class AnimalApp {
  public static void main(String[] args) {
    Dog dog = new Dog("포유류", 2, "수컷", "치와와");
    dog.bark();
    dog.printAnimal();

    //현 클래스 AnimalApp은 Animal 및  Dog하고 전혀 관계가 없다. 그저 호출할뿐
    System.out.println();
    System.out.println("Dog의 year : " + dog.year);
    //방법1] 형변환
    System.out.println("Animal의 year : " + ((Animal)dog).year);
    //방법2] 자식에 부모의 필드를 반환하는 메소드 정의
    System.out.println("Animal의 year : " + dog.getSuperYear());

  }///main
}///class
