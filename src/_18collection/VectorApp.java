package _18collection;

import _15inheritance.Student;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

public class VectorApp {
  public static void main(String[] args) {
    //Vector:List계열 컬렉션
    //컬렉션 객체 생성]
    List<Student> vec = new Vector<>();
    //컬렉션에 저장할 Student객체들 생성
    Student stu1 = new Student("가길동", 20, "서초동", "2026학번");
    Student stu2 = new Student("나길동", 25, "대화동", "2021학번");
    Student stu3 = new Student("다길동", 28, "청담동", "2020학번");
    Student stu4 = new Student("라길동", 30, "성수동", "2015학번");
    Student stu5 = new Student("마길동", 50, "논현동", "2000학번");

    //객체 저장
    vec.add(stu1);
    vec.add(stu2);
    vec.add(stu3);
    vec.add(stu4);
    vec.add(stu5);
    // =
    //List<Student> vec = List.of(stu1, stu2, stu3, stu4, stu5);

    //출력
    System.out.println("[확장 for문]");
    for(Student st : vec) {
      st.printStudent();
    }
    System.out.println("[열거형]");
    Enumeration<Student> em = ((Vector)vec).elements();
    while (em.hasMoreElements()) {
      em.nextElement().printStudent();
    }

    // 문]vec컬렉션에 저장된 Student객체들을
    // 나이가 높은 순으로 재 배치후
    // 출력하여라.(나이순으로 내림차순 정렬)
    // 단,List계열의 get(인덱스) 및 set(인덱스,객체)메소드 사용
    for (int i = 0; i < vec.size(); i++) {
      for (int j = 0; j < vec.size(); j++) {
        if (vec.get(i).age > vec.get(j).age) {
          Student temp = vec.get(i);
          vec.set(i, vec.get(j));
          vec.set(j, temp);
        }//if
      }//for
    }//for
    System.out.println("[나이순 정렬]");
    for(Student st : vec) {
      st.printStudent();
    }

  }///main
}///class
