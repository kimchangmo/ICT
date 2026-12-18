package common;

public class Utils {
  //랜덤하게 숫자 발생 후 중복되지 않게
  //"인자로 전달된 배열"에 저장하는 메소드]
  /**
   * @param computer 중복을 제거한 숫자 저장용 배열
   * @param start 랜덤하게 발생시킬 시작 숫자
   * @param end 랜덤하게 발생시킬 끝 숫자
  */
  public static void setRandomNumber(int[] computer, int start, int end) {
    for (int i = 0; i < computer.length; i++) {
      while (true) {
        //랜덤하게 숫자 발생 시키자
        int random = (int)(Math.random() * (end - start + 1)) + start;
        //랜덤하게 발생시킨 숫자(random)의 중복 여부 체크를 위한 변수 선언
        boolean isDuplicated = false;
        //랜덤하게 발생시킨 숫자(random)와 배열(computer)에 저장된 값의 중복 여부 체크
        for (int k = 0; k <= i-1; k++) {
          if (random == computer[k]) { //중복된 경우
            isDuplicated = true;
            break;
          }
        }
        //중복이 아닌 경우
        if (!isDuplicated) {
          computer[i] = random;
          break;
        }

      }///while
    }///for
  }///setRandomNumber()

  //문자열이 숫자형식인지 아닌지 판단하는 메소드
  /**
   *
   * @param value 숫자 형식인지 아닌지 판단할 대상 문자열
   * @return 숫자 형식이면 true 아니면 false
   *         예) "1004A" = false "1004" = true
   */
  public static boolean isNumber(String value) {
    for (int i = 0; i < value.length(); i++) {
      int codepoint = Character.codePointAt(value, i);
      if (!(codepoint >= '0' && codepoint <= '9')) {
        return false;
      }
    }
    return true;
  }///isNumber()

}///class
