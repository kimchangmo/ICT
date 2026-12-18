package console.academy;

import common.Utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AcademyLogic {
  //[상수]
  // ANSI COLOR CODE : 콘솔에서 텍스트에 색상/스타일 적용시
  // https://gist.github.com/JBlond/2fea43a3049b38287e5e9cefc87b2124
  // 형식 : \e[스타일;색상m
  //  예:\e[0;30m
  //     \e : 코드값 1B
  //     [ : 색상/스타일 지정 시작을 의미
  //     1 : 스타일 코드값(0:초기화,1:BOLD)
  //     ; : 스타일과 색상 구분자
  //     30 : 색상 코드값(텍스트 색은 30~37,배경색은 40~47,밝은색은 60을 더함)
  //     m : 색상/스타일 지정 종료를 의미

  public static final String RESET         = "\u001B[0m";
  public static final String BOLD          = "\u001B[1m";
  public static final String RED           = "\u001B[31m";
  public static final String CYAN          = "\u001B[36m";
  public static final String YELLOW        = "\u001B[33m";
  public static final String GREEN         = "\u001B[32m";
  public static final String BLUE          = "\u001B[34m";
  public static final String MAGENTA       = "\u001B[35m";
  public static final String BRIGHT_CYAN   = "\u001B[96m";
  public static final String BRIGHT_YELLOW = "\u001B[93m";
  public static final String BRIGHT_RED    = "\u001B[91m";
  public static final String BG_CYAN      = "\u001B[46m";
  public static final String BG_BRIGHT_BLACK = "\u001B[100m";

  //최대 입력인원
  public static final int MAX_PERSON = 3;
  //[필드]
  List<Person> person;
  Scanner sc = new Scanner(System.in);

  //[생성자]
  public AcademyLogic() {
    //Student와 Teacher객체를 저장할
    //컬렉션 객체 생성
    person = new ArrayList<>();
  }
  //[메소드]

  // 1]로고용 메소드
  public static void printAcademyTextStyleLogo() {
    System.out.print("""
        ╔══════════════════════════════════════════════════════════════════╗
        ║                                                                  ║
        ║     █████╗  ██████╗ █████╗ ██████╗ ███████╗███╗   ███╗██╗   ██╗  ║
        ║    ██╔══██╗██╔════╝██╔══██╗██╔══██╗██╔════╝████╗ ████║╚██╗ ██╔╝  ║
        ║    ███████║██║     ███████║██║  ██║█████╗  ██╔████╔██║ ╚████╔╝   ║
        ║    ██╔══██║██║     ██╔══██║██║  ██║██╔══╝  ██║╚██╔╝██║  ╚██╔╝    ║
        ║    ██║  ██║╚██████╗██║  ██║██████╔╝███████╗██║ ╚═╝ ██║   ██║     ║
        ║    ╚═╝  ╚═╝ ╚═════╝╚═╝  ╚═╝╚═════╝ ╚══════╝╚═╝     ╚═╝   ╚═╝     ║
        ║                                                                  ║
        ║          :: Academic Management System v1.0 ::                   ║
        ╚══════════════════════════════════════════════════════════════════╝
        """);
  }
  public static void printSpringBootStyle(){
    System.out.println("""
      %s
          _                      _                 \s
         / \\   ___ __ _  ___  __| | ___ _ __ ___  _   _\s
        / _ \\ / __/ _` |/ _` |/ _` |/ _ \\ '_ ` _ \\| | | |
       / ___ \\ (_| (_| | (_| | (_| |  __/ | | | | | |_| |
      /_/   \\_\\___\\__,_|\\__,_|\\__,_|\\___|_| |_| |_|\\__, |
      ==============================================|__/
      %s%s:: Academic Management System v1.0 ::%s"""
      .formatted(BOLD+BRIGHT_CYAN, RESET, BOLD+BLUE, RESET));

  }////////printSpringBootStyle
  /// ////////////////////printAcademyTextStyleLogo
  // 2]메뉴 메시지용 메소드
  public static void printMenuMessage(String style,String message){
    System.out.println(String.format("%s%s",style,message));
  }//////////////printMenuMessage
  // 3]메인 메뉴 출력용 메소드
  public void printMainMenu() {
    // 1.로고 출력
    //printAcademyTextStyleLogo();
    //printSpringBootStyle();
    // 2.메인 메뉴 출력
    String m1 = GREEN             + "[+] 1.입력"     + RESET;
    String m2 = BRIGHT_CYAN       + "[>] 2.출력"     + RESET;
    String m3 = YELLOW            + "[*] 3.수정"     + RESET;
    String m4 = BRIGHT_RED        + "[-] 4.삭제"     + RESET;
    String m5 = BLUE              + "[?] 5.검색"     + RESET;
    String m6 = MAGENTA           + "[S] 6.파일저장" + RESET;
    String m9 = BOLD + BRIGHT_RED + "[X] 9.종료"     + RESET;
    
    System.out.print("""
        %s
        ========================================================================
                                    %s[ 메 인  메 뉴 ]%s
        %s------------------------------------------------------------------------%s
          %s    %s    %s    %s
          %s    %s    %s
        %s========================================================================
        """
        .formatted(
            BOLD+YELLOW,
            BG_CYAN, RESET,
            BOLD+YELLOW, RESET,
            m1, m2, m3, m4,
            m5, m6, m9,
            YELLOW
        ));

    // 3.메뉴 메시지 출력
    printMenuMessage(BOLD+RED,"메인 메뉴 번호를 입력하세요?" + RESET);
  }

  //4.메뉴 번호 입력용 메소드
  //메인 메뉴/서브 메뉴에 공통으로 사용
  public int getMenuNumber() {
    while (true) {
      try {
        return Integer.parseInt(sc.nextLine());
      } catch (NumberFormatException e) {
        System.out.println(RED + "메뉴번호는 숫자만");
      }
    }//while

  }

  /**
   * 5]메인메뉴 번호에 따른 분기용 메소드
   * @param mainMenu
   */
  public void seperateMainMenu(int mainMenu) {
    switch (mainMenu) {
      case 1 -> {
        while (true) {
          //서브메뉴 출력
          printSubMenu();
          //서브메뉴 번호입력
          int subMenu = getMenuNumber();
          //메인 메뉴로 이동
          if(subMenu == 7) {
            break;
          }
          switch (subMenu) {
            case 1,2 -> setPerson(subMenu); //학생, 교사 입력용 메소드
            default -> System.out.println("서브메뉴 번호에 없음");
          }
        }//while
      }
      case 2 -> printPerson();
      case 3 -> updatePerson();
      case 4 -> deletePerson();
      case 5 -> searchPerson();
      case 6 -> System.out.println("파일저장");
      case 9 -> {
        System.out.println("프로그램을 종료합니다.");
        System.exit(0);
      }
      default -> System.out.println("메인메뉴 번호에 없음");
    }
  }


  //6] 서브 메뉴 출력용 메소드
  private void printSubMenu() {
    String m1 = GREEN              + "1.학생 \uD83E\uDDD1\uD83C\uDFFB\u200D\uD83C\uDF93" + RESET;
    String m2 = BRIGHT_CYAN       + "2.교사 \uD83E\uDDD1\uD83C\uDFFB\u200D\uD83C\uDFEB" + RESET;
    String m3 = YELLOW             + "7.메인메뉴로 이동 \uD83D\uDD1D" + RESET;

    System.out.print("""
        %s========================================================================
                                    %s[ 서 브  메 뉴 ]%s
        %s------------------------------------------------------------------------%s
          %s    %s    %s
        %s========================================================================
        """
        .formatted(
            BOLD+YELLOW,
            BG_BRIGHT_BLACK, RESET,
            BOLD+YELLOW, RESET,
            m1, m2, m3,
            YELLOW
        ));

    // 3.메뉴 메시지 출력
    printMenuMessage(BOLD+CYAN,"서브 메뉴 번호를 입력하세요?" + RESET);
  }

  /**
   * 7] 서브 메뉴에 따른 학생/교사 입력 메소드
   * @param subMenu 서브 메뉴 번호(1 : 학생, 2 : 교사)
   */
  private void setPerson(int subMenu) {
    //최대 인원이 채워졌는지 체크 후 입력
    if (person.size() == MAX_PERSON) {
      System.out.println("정원 초과");
      return;
    }
    //정원 미달 경우
    System.out.println("이름 입력 : ");
    String name = sc.nextLine().trim();

    int age = getAge("나이 입력 : ");

    //학생과 교사를 구분해서 입력받기
    switch (subMenu) {
      case 1 -> { //학생
        System.out.println("학번 입력 : ");
        String studentIdNumber = sc.nextLine().trim();
        person.add(new Student(name,age,studentIdNumber));
      }
      default -> { //교사
        System.out.println("가르치는 과목 입력 : ");
        String subject = sc.nextLine().trim();
        person.add(new Teacher(name,age,subject));
      }
    }

  }

  //8] 학생/교사 정보 출력 메소드
  private void printPerson() {
    if (person.isEmpty()) {
      System.out.println("저장된 정보가 없어요.");
      return;
    }
    //저장된 객체가 있는경우
    //학생과 교사가 섞여서 출력
    //for (Person per : person) {
    //  per.printProfile();
    //}

    /*
		 아래 형식대로 출력하여라
		 [학생 목록]
		 이름:가학생,나이:20,학번:2025학번
		 이름:나학생,나이:22,학번:2023학번
		 [교사 목록]
		 이름:다교사,나이:45,과목:인공지능
		*/
    StringBuffer student = new StringBuffer();
    StringBuffer teacher = new StringBuffer();
    //타이틀 표시 여부 파악용
    int countOfStudent = 0,  countOfTeacher = 0;

    //System.out.println("[학생 목록]");
    for (Person stu : person) {
      if (stu instanceof Student) {
        student.append(stu.getProfile()+"\n");
        countOfStudent++;
      }
    }

    //System.out.println("[교사 목록]");
    for (Person teach : person) {
      if (teach instanceof Teacher) {
        teacher.append(teach.getProfile()+"\n");
        countOfTeacher++;
      }
    }
    //저장된 학생 혹은 교사가 있는 경우만 타이틀 표시
    if (countOfStudent != 0) {
      student.insert(0, "[학생 목록]\n");
    }
    if (countOfTeacher != 0) {
      teacher.insert(0, "[교사 목록]\n");
    }
    //출력
    System.out.println(student.toString().trim()+"\n"+teacher.toString().trim()+"\n");

  }

  //9] 검색하는 메소드
  private void searchPerson() {
    Person findPerson = findByName("검색");
    if (findPerson != null) {
      System.out.println(String.format(">> %s로 검색한 결과", findPerson.name));
      findPerson.printProfile();
    }
  }

  /**
   * 검색/수정/삭제시 이름으로 사람을 찾는 공통 메소드
   * @param titleMessage 사용자에게 표시할 타이틀 메시지
   *                     ex) "수정" -> 수정할 사람의 이름 입력 :
   * @return
   */
  private Person findByName(String titleMessage) {
    System.out.println(titleMessage + "할 사람의 이름 입력 : ");
    String name = sc.nextLine().trim();
    for (Person per : person) {
      if (per.name.equals(name)) {
        //정보 출력
        return per;
      }
    }
    //찾는 이름이 없는경우
    System.out.println(String.format(">> %s로 검색된 정보가 없어요", name));
    return null;
  }

  //10] 삭제하는 메소드
  private void deletePerson() {
    Person findPerson = findByName("삭제");
    if (findPerson != null) {
      System.out.println(String.format(">> %s의 정보를 삭제합니다", findPerson.name));
      person.remove(findPerson);
    }
  }

  //11] 수정하는 메소드
  // 나이 수정
  // 학생 : 학번, 교사 : 과목 수정
  private void updatePerson() {
    Person findPerson = findByName("수정");
    if (findPerson != null) {
      //공통 : 나이수정
      findPerson.age = getAge(String.format(">> (수정전 나이 : %s살) 몇 살로 수정할것인가 : ", findPerson.age));

      //학생인지 교사인지 판단(타입으로)
      if (findPerson instanceof Student) {
        System.out.println(String.format(">> (수정전 학번 : %s) 몇 학번으로 수정할것인가 : ", ((Student) findPerson).studentIdNumber));
        ((Student) findPerson).studentIdNumber = sc.nextLine().trim();
      } else {
        System.out.println(String.format(">> (수정전 .과목 : %s) 무슨과목으로 수정할것인가 : ", ((Teacher) findPerson).subject));
        ((Teacher) findPerson).subject = sc.nextLine().trim();
      }
      System.out.printf("%s가 다음과 같이 수정되었습니다%n", findPerson.name);
      findPerson.printProfile();
    }
  }

  /**
   * 입력/수정 시 나이를 입력받는 공통 메소드
   * @param infoMessage 입력/수정 시 사용자에게 표시할 메시지
   * @return
   */
  private int getAge(String infoMessage) {
    int age;

    while (true) {
      System.out.println(infoMessage);
      String strAge = sc.nextLine().trim();
      if (Utils.isNumber(strAge)) { //숫자인 경우
        age = Integer.parseInt(strAge);
        break;
      }
      System.out.println("나이는 숫자만 입력하세요.");
    }//while
    return age;
  }

}///class
