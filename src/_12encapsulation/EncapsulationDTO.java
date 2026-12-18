package _12encapsulation;

public class EncapsulationDTO {
  //필드 -캡슐화
  private String name; //예금주
  private String accNo; //계좌번호
  private int balance; //잔액
  //게터 와 세터를 통해 외부 클래스에서 접근 가능

  //Getter : 필드에 저장된 값을 반환하는 메소드
  public String getName() {
    return name;
  }

  public String getAccNo() {
    return accNo;
  }

  public int getBalance() {
    return balance;
  }

  //Setter : 필드에 인자로 받은값으로 설정
  public void setName(String username) {
    this.name = username;
  }

  public void setAccNo(String accNo) {
    this.accNo = accNo;
  }

  public void setBalance(int balance) {
    this.balance = balance;
  }

}///class
