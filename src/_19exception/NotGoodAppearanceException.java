package _19exception;

//사용자 정의 예외 클래스 만들기

//1]Exception클래스를 상속받아 예외 클래스로 만든다.
public class NotGoodAppearanceException extends Exception {
  //2] 생성자 정의
  //기본 생성자로 생성시 정해진 예외 메시지 생성
  public NotGoodAppearanceException() {
    super("복장 불량은 입장 불가");
  }
  //예외 메시지를 상황에 맞게 커스텀하게 전달
  public NotGoodAppearanceException(String message) {
    super(message);
  }
}///class
