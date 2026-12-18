package _15inheritance;

public class PersonApp {
  public static void main(String[] args) {
    //자식의 생성자 호출시:
    //부모 기본 생성자(디폴트) -> 자식 생성자
    Student student1 = new Student();
    student1.printStudent();
    student1.name = "가길동";
    student1.age = 20;
    student1.addr = "종각";
    student1.stNumber = "26학번";
    student1.printStudent();
    student1.study();

    //인자 생성자로 Student객체 생성
    Student student2 = new Student("나길동", 25, "파주", "23학번");
    System.out.println(student2.getStudent());

    //Teacher 기본 생성자 미 정의
    //Teacher teacher = new Teacher(); //[x]
    //인자 생성자로 Teacher객체 생성
    Teacher teacher = new Teacher("다길동", 40, "부산", "인공지능");
    teacher.printTeacher();
    teacher.teach();

  }///main
}///class
