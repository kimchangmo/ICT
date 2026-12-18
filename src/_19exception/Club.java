package _19exception;

public class Club {
  void entrance(String clothes, int age) throws NotGoodAppearanceException {
    //조건에따라 내가만든 예외 던지기
    if("남루".equals(clothes)) {
      throw new NotGoodAppearanceException();
    } else if ("정장".equals(clothes) && age < 20) {
      throw  new NotGoodAppearanceException("나이가 너무 어리다");
    } else if ("정장".equals(clothes) && age > 40) {
      throw  new NotGoodAppearanceException("나이가 너무 많다");
    }

    System.out.println("입장하세요");
  }
}///class
