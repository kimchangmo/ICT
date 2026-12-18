package _12encapsulation;
/*
캡술화

캡술화(은닉화)]
-관련있는 데이타를 하나로 묶는것
-멤버변수(필드)에 외부에서(다른 클래스) 접근 못하도록
 막는 것
 단,메소드를 통해서 멤버변수의 값을 읽거나 설정하도록 한다.

 -Getter]접근지정자가 private인
         멤버변수의 값을 읽을 수 있는 메소드
 private int name;
	형식:
	public 반환타입(해당 멤버변수의 자료형) get멤버변수명(){

		return 멤버변수명;
	}
	예]
	private int money;
	//-getter
	public int getMoney(){

		return money;
	}

	-Setter]private한 멤버변수에 값을 설정하는 메소드
	public void set멤버변수명(매개변수타입(멤버변수의 타입) 매개변수명){
		멤버변수명=매개변수명;
	}
	//-setter
	public void setMoney(int m){
		this.money = m;
	}
*/
public class EncapsulationApp {
  public static void main(String[] args) {
    EncapsulationDAO dao = new EncapsulationDAO();
    dao.printAccount(); //초기화 안했으므로 null,0 출력

    dao.initialize("홍길동", "123-4567", 10000);
    dao.printAccount(); //초기화 후 출력

    dao.deposit(5000); //입금
    dao.printAccount(); //입금 후 출력

    dao.withdraw(20000); //인출
    dao.printAccount(); //인출 후 출력

    dao.withdraw(10000); //인출
    dao.printAccount(); //인출 후 출력

  }///main
}///class
