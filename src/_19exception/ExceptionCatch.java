package _19exception;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
	-catch절을 여러개 사용할 수 있다
	-여러개 사용시 자식 예외클래스부터 catch해야 한다
	-부모 예외 클래스를 자식 예외 클래스보다 상위에
	 위치시켜 놓으면 부모가 예외를 모두 잡아버리기
	 때문에
	 자식예외클래스의 catch절에는
	 unreachable catch block이되어
	 컴파일이 안된다.
*/
public class ExceptionCatch {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] arr = new int[2];

    try {
      System.out.println("arr[0]에 입력할 숫자 :");
      String fNum = sc.nextLine();
      arr[0] = Integer.parseInt(fNum);

      System.out.println("arr[1]에 입력할 숫자 :");
      arr[1] = sc.nextInt();

      System.out.println("두 숫자 나누기 : " + arr[0]/arr[1]);
    }
    //※여러개의 catch불락 사용시 부모 예외클래스는
    //항상 맨 아래에 위치 시켜라
    /*
    catch (Exception e) {}
    catch (NumberFormatException e) {}
    catch (InputMismatchException e) {}
    catch (ArithmeticException e) {}
    */
    /*
    catch (NumberFormatException e) {
      System.out.println("arr[0]에는 숫자만...");
    }
    catch (InputMismatchException e) {
      System.out.println("arr[1]에는 숫자만...");
    }
    catch (ArithmeticException e) {
      System.out.println("0으로 나눌수 없어요");
    }
    catch (Exception e) {
      System.out.println("관리자에게 문의하세요");
    }
    */
    //Exception으로 모든 예외를 다 처리한다
    catch (Exception e) {
      //모든 예외에서 동일
      //System.out.println("관리자에게 문의하세요");

      //예외 상황에 맞게 맞춤형 예외 메시지 표시
      if (e instanceof  NumberFormatException) {
        System.out.println("arr[0]에는 숫자만...");
      } else if (e instanceof InputMismatchException) {
        System.out.println("arr[1]에는 숫자만...");
      } else if (e instanceof ArithmeticException) {
        System.out.println("0으로 나눌수 없어요");
      } else {
        System.out.println("관리자에게 문의하세요");
      }
    }

  }///main
}///class
