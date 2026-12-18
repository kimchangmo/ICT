package _06abstraction;

//은행계좌를 추상화 한다.
class Account {
  //[필드]
  String name; //예금주
  String accNo; //계좌번호
  long balance; //잔액

  //[멤버 메소드]

  //입금
  void deposit(long money) {
    balance += money;
    System.out.println(money + "원 이 입금 되었습니다.");
  }
  //출금
  void withDraw(long money) {
    if (balance < money) {
      System.out.println("잔액이 부족합니다.");
      return;
    }
    //잔액이 충분한 경우
    balance -= money;
    System.out.println(money + "원 이 출금 되었습니다.");
  }
  //통장정보 출력
  void printAccount() {
    System.out.println("""
        [%s 님의 계좌정보]
        계좌번호 : %s
        잔액 : %s"""
        .formatted(name, accNo, balance));
  }
}

public class AccountApp {
  public static void main(String[] args) {
    Account account1 = new Account();
    account1.printAccount();
    account1.name = "만수르";
    account1.accNo = "1234 - 5678";
    account1.balance = 99999999999999L;
    account1.printAccount();
    //인출
    account1.withDraw(999999999999999999L);
    account1.withDraw(9999999);
    account1.printAccount();
    //입금
    account1.deposit(1888);
    account1.printAccount();

    Account account2 = new Account();
    account2.name = "나길동";
    account2.accNo = "4545 - 7878";
    account2.balance = 500;
    account2.printAccount();
  }///main
}///class
