package homework;

import common.Utils;

import java.util.Scanner;

public class KimChangMo20261209 {

  static void printRainbow(String text) {
    String[] colors = {
      "\u001B[31m",
      "\u001B[33m",
      "\u001B[32m",
      "\u001B[36m",
      "\u001B[34m",
      "\u001B[35m"
    };

    for (int i = 0; i < text.length(); i++) {
      System.out.print(colors[i % colors.length] + text.charAt(i));
    }
    System.out.print("\u001B[0m");
  }

  static void printLotto(int[] computer) {
    printRainbow("로또번호 생성");
    System.out.println();
    for (int i = 0; i < computer.length; i++) {
      printRainbow(String.valueOf(computer[i]));
      if (i < computer.length - 1) {
        printRainbow(" / ");
      }
    }
    System.out.println();
  }

  static String shutDown() {
    Scanner sc = new Scanner(System.in);

    printRainbow("종료하려면 x 나 X 를 입력하세요.");
    System.out.println();
    String user = sc.nextLine();

    return user;
  }

  public static void main(String[] args) {
    //사용자가 X 나 x를 입력하면 프로그램은 종료되고 기타 아무 키나
    //입력하면
    //계속 로또번호가 발생되도록 하여라

    //지문 1] 6개의 숫자를 저장할 배열 선언및 메모리 할당
    while (true) {
      int[] computer = new int[6];
      //지문 2] 랜덤 하게 숫자를 발생시켜 배열에 저장하는 메소드 호출
      Utils.setRandomNumber(computer, 1, 45);

      //지문 3] 로또 번호를 출력하는 메소드 호출
      KimChangMo20261209.printLotto(computer);

      //지문 4] 로또 발생 계속 여부를 판단하는 메소드 호출(x나 X입력시 종료 그외는 계속 로또 번호 출력)
      String end = KimChangMo20261209.shutDown();
      if (end.equals("x") || end.equals("X")) {
        printRainbow("종료");
        System.out.println();
        break;
      }
    }

  }///main
}///class
