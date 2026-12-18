package _19exception;

public class ClubApp {
  Club club = new Club();

  void checkClub(String clothes, int age) {
    try {
      club.entrance(clothes,age);
    } catch (NotGoodAppearanceException e) {
      System.out.println(e.getMessage());
    }
  }

  public static void main(String[] args) {
    ClubApp app = new ClubApp();
    app.checkClub("남루", 25);
    app.checkClub("정장", 12);
    app.checkClub("정장", 78);
    app.checkClub("정장", 25);

  }///main
}///class
