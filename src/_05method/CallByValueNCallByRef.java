package _05method;
  public class CallByValueNCallByRef {
    //※메소드 호출(Call)과 관련된 개념으로 매개변수에 값을 전달(복사)하면
    //  Call by Value고
    //  매개변수에 메모리의 주소값을 전달(복사)하면
    //  Call by Reference다

    /*
    매개 변수의 타입이 기본 자료형(primative type)인 경우:
    Call By Value(값에 의한 호출)
    :값이 매개변수에 전달됨
    */
    //Call By Value 메소드 정의
    static void callByValue(int first, int second) {
      int temp = first;
      first = second;
      second = temp;

      System.out.printf("[Call By Value 메소드 內] first : %s second : %s%n", first, second);
    }
    /*
    매개변수의 타입이 참조형(배열,클래스,인터페이스등) 인 경우:
    call by reference(참조에 의한 호출)
    값이 아니라 주소값이 매개변수에 전달됨.
    "같은 메모리를 참조"한다
    - call by reference를 적용해서 매개변수에 여러개의 값을 동시에 전달
      할 수도 있고 또한 여러개의 값을 반환할 수 있다.
      (반환타입이 void여도 반환되는 효과가 일어남)
    */
    //call by reference 메소드 정의
    static void callByRef(int arr[]) {
      System.out.println("arr = " + arr);
      int temp = arr[1];
      arr[1] = arr[0];
      arr[0] = temp;

      System.out.printf("[Call By reference 메소드 內] arr[0] : %s arr[1] : %s%n", arr[0], arr[1]);
    }

    public static void main(String[] args) {
      int first = 1, second = 10;

      System.out.printf("[Call By Value 메소드 호출전] first : %s second : %s%n", first, second);
      callByValue(first, second);
      System.out.printf("[Call By Value 메소드 호출후] first : %s second : %s%n", first, second);

      int ref[] = new int[2];
      System.out.println("ref = " + ref);
      ref[0] = 1;
      ref[1] = 10;

      System.out.printf("[Call By Value 메소드 호출전] ref[0] : %s ref[1] : %s%n", ref[0], ref[1]);
      callByRef(ref);
      System.out.printf("[Call By Value 메소드 호출후] ref[0] : %s ref[1] : %s%n", ref[0], ref[1]);

    }///main
}///class
