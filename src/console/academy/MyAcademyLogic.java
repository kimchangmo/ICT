package console.academy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MyAcademyLogic {
  List<Person> person;

  String R = "\033[0m";
  String W = "\033[97m";
  String C = "\033[96m";
  String G = "\033[92m";
  String P = "\033[95m";
  String B = "\033[94m";

  String RED    = "\033[38;2;255;50;100m";
  String ORANGE = "\033[38;2;255;140;50m";
  String YELLOW = "\033[38;2;255;230;70m";
  String GREEN  = "\033[38;2;50;255;150m";
  String BLUE   = "\033[38;2;50;150;255m";
  String PURPLE = "\033[38;2;180;80;255m";
  String PINK   = "\033[38;2;255;80;210m";

  Scanner sc =  new Scanner(System.in);

  public MyAcademyLogic() {
    //Student 와 Teacher객체를 저장할 컬렉션 객체 생성
    person = new ArrayList<>();
  }

  //[메소드]

  //1]로고용 메소드
  public void printAcademyTextStyleLogo() {
    System.out.print(
        C + """
    ╔══════════════════════════════════════════════════════════════════════╗
    ║                                                                      ║
    ║                         ✦  W E L C O M E  ✦                          ║
    ║                                                                      ║
    """ +
            RED + """
    ║     █████╗  ██████╗ █████╗ ██████╗ ███████╗███╗   ███╗██╗██╗  ██╗    ║
    """ +
            ORANGE + """
    ║    ██╔══██╗██╔════╝██╔══██╗██╔══██╗██╔════╝████╗ ████║██║╚██╗██╔╝    ║
    """ +
            YELLOW + """
    ║    ███████║██║     ███████║██║  ██║█████╗  ██╔████╔██║██║ ╚███╔╝     ║
    """ +
            GREEN + """
    ║    ██╔══██║██║     ██╔══██║██║  ██║██╔══╝  ██║╚██╔╝██║██║ ██╔██╗     ║
    """ +
            BLUE + """
    ║    ██║  ██║╚██████╗██║  ██║██████╔╝███████╗██║ ╚═╝ ██║██║██╔╝ ██╗    ║
    """ +
            PURPLE + """
    ║    ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝╚═════╝ ╚══════╝╚═╝     ╚═╝╚═╝╚═╝  ╚═╝    ║
    """ +
            C + """
    ║                                                                      ║
    ║                ✧ A C A D E M I X   U L T I M A T E ✧                 ║
    ║                                                                      ║
    ╠══════════════════════════════════════════════════════════════════════╣
    ║                                                                      ║
    ║                    ◈ SYSTEM CONTROL CENTER ◈                         ║
    ║                                                                      ║
    ╠══════════════════════════════════════════════════════════════════════╣
    """ +
            BLUE + """
    ║                                                                      ║
    ║      [ 01 ]   ✦   학생 정보 입력          REGISTER STUDENT           ║
    ║                                                                      ║
    ║      [ 02 ]   ✦   학생 정보 출력          VIEW STUDENT DATA          ║
    ║                                                                      ║
    """ +
            PURPLE + """
    ║      [ 03 ]   ✦   학생 정보 수정          UPDATE RECORD              ║
    ║                                                                      ║
    """ +
            RED + """
    ║      [ 04 ]   ✦   학생 정보 삭제          DELETE RECORD              ║
    ║                                                                      ║
    """ +
            YELLOW + """
    ║      [ 05 ]   ✦   학생 정보 검색          SEARCH DATABASE            ║
    ║                                                                      ║
    """ +
            GREEN + """
    ║      [ 06 ]   ✦   파일 저장               SAVE DATA                  ║
    """ +
            C + """
    ║                                                                      ║
    ╠══════════════════════════════════════════════════════════════════════╣
    """ +
            PINK + """
    ║                                                                      ║
    ║      [ 09 ]   ✧   프로그램 종료          SHUTDOWN SYSTEM             ║
    ║                                                                      ║
    """ +
            C + """
    ╠══════════════════════════════════════════════════════════════════════╣
    """ +
            GREEN + """
    ║                                                                      ║
    ║      ● SYSTEM STATUS : ONLINE                                        ║
    ║      ● DATABASE      : CONNECTED                                     ║
    ║      ● SECURITY      : ACTIVE                                        ║
    ║      ● VERSION       : 1.0.0                                         ║
    ║                                                                      ║
    """ +
            C + """
    ╚══════════════════════════════════════════════════════════════════════╝
    """ + R
    );
  }////////printAcademyTextStyleLogo

  //2] 메뉴 메시지용 메소드
  public static void printMenuMessage(String style, String message) {
    System.out.println(String.format("%s%s", style, message));
  }///////printMenuMessage

  /*
    3]메인 메뉴 출력용 메소드
    매개변수:NO
    반환타입:void
  */

  public void printMainMenu() {
    //로고 출력
    printAcademyTextStyleLogo();

    //메인메뉴 출력
    System.out.print(
        P + "\n ╔══════════════════════ " +
            B + "COMMAND INPUT" +
            P + " ════════════════════════════╗\n" //+
            //G + "                 ➤ " + W + "메뉴 번호를 입력하세요 : " + YELLOW + "➜ " + R
    );

    //3. 메뉴 메시지 출력
    printMenuMessage("                 ➤  ", "메뉴 번호를 입력하세요 : ");

  }
}///class
