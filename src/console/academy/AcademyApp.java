package console.academy;
/*
	실행 가능한 jar파일로 패키징
	1. File -> Project Structure
	2. Project Settings섹션의 Artifacts  선택후
	   +버튼 클릭 ->Jar->From modules with dependencies..
	3. Main Class항목에서 Jar로 묶을 main()메소드가 있는 클래스를 지정
	   나머지는 디폴트로 그대로 둔다
	   apply->ok

	4.Build ->Build Artifacts...클릭후
	  프로젝트명:jar->Build클릭
	  out/artifacts폴더에 jar 파일이 생성된다
*/
public class AcademyApp {
  public static void main(String[] args) {
    AcademyLogic logic = new AcademyLogic();
    // 1.로고 출력
    //printAcademyTextStyleLogo();
    //logic.printSpringBootStyle();
    // =
    AcademyLogic.printSpringBootStyle();

    while (true) {
      //1.메인 메뉴 출력
      logic.printMainMenu();
      //2.메인 메뉴번호 입력받기
      int mainMenu = logic.getMenuNumber();
      //3.메인 메뉴 번호에따른 분기
      logic.seperateMainMenu(mainMenu);
    }

  }///main
}///class
