package homework;

public class KimChangMo20261207 {
  public static void main(String[] args) {
    //출력 예]
    //for문버전과 while문 버전 두가지로 출력하여라
    //* * * * *
    //* * * *
    //* * *
    //* *
    //*
    System.out.println("for문 사용시 : ");
    for (int j = 0; j < 5; j++) {
      for (int k = 0; k < 5; k++) {
        if (k >= j) {
          System.out.printf("%-3s", '*');
        }
      }
      System.out.println();
    }
    System.out.println("while문 사용시 : ");
    int j = 0;

    while (j < 5) {
      int k = 4;
      while (k >= j) {
        System.out.printf("%-3s", '*');
        k--;
      }
      j++;
      System.out.println();
    }
  }///main
}///class
