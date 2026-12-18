package console;

import java.io.IOException;
import java.util.Scanner;

/*
 * Math클래스의 random()메소드:
 * 0.0사이에서 1.0사이의 double형값을 무작위로 발생시켜주는 메소드(단,1.0은 미 포함)
 *
 * 특정 범위의 숫자를 랜덤하게 발생 시키려면
 *
 * (int)(Math.random()*차이값)+시작값
 * 단,끝값은 포함 안됨
 * 끝값을 포함 시키려면
 * (int)(Math.random()*(차이값+1))+시작값
 *
 * 예] 5부터 15사이의 숫자를 랜덤하게 발생시키려면
 * 차이값: 15-5 =10;
 * 시작값: 5
 * 끝값:15
 *
 * (int)(Math.random()*10)+5 : 단,15는 발생 안됨
 *
 * 끝값도 발생시키려면
 * (int)(Math.random()*11)+5
 */
public class RockPaperScissors {
  public static final int SCISSORS = 1;
  public static final int ROCK = 2;
  public static final int PAPER = 3;
  public static final int EXIT = 9;

  public static void main(String[] args) throws IOException {
    Scanner sc = new Scanner(System.in);
    while (true) {
      //메뉴 출력
      System.out.println("""
        ==========[메뉴 번호]==========
        1.가위 2.바위 3.보 9.게임종료
        ===============================
        위 메뉴 번호를 입력하세요""");

      //컴퓨터는 숫자를 랜덤하게 발생
      int computer = (int)(Math.random()*3)+1;

      //사용자 숫자 입력
      int user = Integer.parseInt(sc.nextLine()); //?

      //Switch Expression 문으로 메뉴번호 체크
      boolean isNormal = switch (user) {
        case SCISSORS, ROCK, PAPER, EXIT ->
          true;
        default -> {
          System.out.println("비 정상적인 값 입니다. 재입력 하세요.");
          yield false;
        }
      };
      //값이 비정상이면 가위바위보 하지않고 loop 맨위로 돌아감
      if (!isNormal) {
        continue;
      }

      //게임종료
      if (user == EXIT) {
        break;
      }

      //USER 와 COMPUTER 가 낸 결과확인
      System.out.printf("[USER : %s COMPUTER : %s]%n",
        user == SCISSORS ? "가위" : user == ROCK ? "바위" : "보",
        computer == SCISSORS ? "가위" : computer == ROCK ? "바위" : "보"
      );

      //가위바위보 결과
      //if (user == SCISSORS && computer == PAPER ||
      //    user == ROCK && computer == SCISSORS ||
      //    user == PAPER && computer == ROCK) {
      //if (((user - computer) + 3) % 3 == 1) {
      //  System.out.println("USER WIN");
      //} else if (user == computer) {
      //  System.out.println("DRAW");
      //} else {
      //  System.out.println("COMPUTER WIN");
      //}
      String gameResult = switch (((user - computer) + 3) % 3) {
        case 1 -> "YOU WIN";
        case 0 -> "DRAW";
        default -> "YOU LOSE";
      };
      System.out.println(gameResult);
    }//while
    System.out.println("게임 종료.");
  }///main
}////class
