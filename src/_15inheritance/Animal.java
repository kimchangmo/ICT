package _15inheritance;

public class Animal {
  String species; //종류
  int year;
  String gender;

  //부모에 인자 생성자를 정의할때는 기본생성자를 항상 만들어놓자
  public Animal() {}

  //[인자 생성자]
  public Animal(String species, int year, String gender) {
    this.species = species;
    this.year = year;
    this.gender = gender;
  }

  void printAnimal() {
    System.out.print(String.format("종 : %s, 나이 : %s, 암수 : %s", species, year, gender));
  }

}///class
