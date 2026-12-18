package _12encapsulation;
/*
EncapsulationDTO 에 저장된 데이타를 가공 처리하는 로직을 갖는 클래스

  - 초기화 로직
  - 입금하는 로직
  - 인출하는로직
  - 통장 정보를 출력하는 로직
*/
public class EncapsulationDAO {
  //필드
  private EncapsulationDTO capDto = new EncapsulationDTO(); //EncapsulationDTO 객체 생성
  //[멤버 메소드]

  // - 초기화 로직
  public void initialize(String name, String accNo, int balance) {
    //세터로 필드값 설정
    capDto.setName(name);
    capDto.setAccNo(accNo);
    capDto.setBalance(balance);
    //printAccount();
  }

  // - 입금하는 로직
  public void deposit(int money) {
    capDto.setBalance(capDto.getBalance() + money); //현재 잔액 + 입금액
    System.out.println(money + "원 입금 완료");
  }

  // - 인출하는 로직
  public void withdraw(int money) {
    if (capDto.getBalance() < money) {
      System.out.println("잔액이 부족합니다.");
      return;
    } else {
      capDto.setBalance(capDto.getBalance() - money); //현재 잔액 - 인출액
      System.out.println(money + "원 인출 완료");
    }
  }
  
  // - 통장 정보를 출력하는 로직
  public void printAccount() {
    //System.out.println("예금주: " + capDto.getName());
    //System.out.println("계좌번호: " + capDto.getAccNo());
    //System.out.println("잔액: " + capDto.getBalance());

    System.out.println("""
        [%s님의 통장 정보]
        계좌번호: %s
        잔액: %d""".formatted(capDto.getName(), capDto.getAccNo(), capDto.getBalance()));
  }

}///class
