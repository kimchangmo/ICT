package _18collection;

import _15inheritance.Student;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

/*
HashSet: Set(인터페이스)계열의 컬렉션 클래스
• 중복 저장 불가.
• 순서 없이 저장.
• 데이타 꺼내올때: iterator()
*/
public class HashSetApp {
  public static void main(String[] args) {
    /*
		 컬렉션 클래스들 : Generic Type에 속한다 즉 인스턴스화 할때 타입 파라미터(<T>또는 <E>)를 지정한다
		                예] HashSet<E>형태다
		                <E>를 지정하지 않은 타입을 Raw Type이라 한다
		*/
    //1]<T>타입 파라미터에 타입을 지정 안 한경우]
    //  -어느 타입의 객체든 저장 가능.

    //1-1]객체를 저장할 컬렉션 생성
    HashSet set = new HashSet<>(); //이때 HashSet는 Raw Type
    //1-2]컬렉션에 저장할 객체를 생성
    String strObj1 = "JAVA";
    String strObj2 = new String("world");
    LocalDate lDate = LocalDate.now();
    Integer intObj = Integer.valueOf(1004);
    Student stuObj = new Student("김길동", 20 ,"종각", "2026학번");
    //1-3]컬렉션에 객체 저장 - boolean add(Object)
    System.out.println(set.add(strObj1) ? "저장 성공" : "저장 실패");
    System.out.println(set.add(strObj2));
    set.add(lDate);
    set.add(intObj);
    set.add(stuObj);
    //1-4]컬렉션에 저장된 객체수 얻기 : int size()
    System.out.println("중복 저장전 저장된 객체 수 : " + set.size());
    //1-5]중복 저장[x]-저장이 안됨(즉,add()메소드가 false반환)
    System.out.println(set.add(stuObj) ? "저장 성공" : "저장 실패");
    System.out.println("중복 저장후 저장된 객체 수 : " + set.size());
    System.out.println("[반복기 사용]");

    /*
		   Iterator의 주요 추상 메소드]
		  ※Iterator는
		   데이타가 순서 있게 저장된 자료구조(List 계열)
		   혹은
		   순서 없이 저장된 자료구조(Set계열)에서
		   데이타를 꺼내올때 사용하는 타입(인터페이스)
		   단,확장 for문 써도 무방

		   hasNext():꺼내올 객체가 있으면 true 반환
		                           없으면 false 반환.
		   hasNext()메소드로 판단 후
		   next()메소드로 꺼내 온다
    */

    //1-6]iterator()메소드로 Iterator타입의 인스턴스 얻기
    Iterator it = set.iterator();
    while (it.hasNext()) {
      Object obj = it.next();
      if(obj instanceof String) {
        System.out.println("String타입 : " + obj);
      } else if(obj instanceof LocalDate) {
        System.out.println("LocalDate타입 : " + obj);
      } else if(obj instanceof Integer) {
        System.out.println("Integer타입 : " + obj);
      } else if(obj instanceof Student) {
        System.out.println("Student타입 : " + ((Student)obj).getStudent());
      }
    }//while

    //※모든 객체 꺼내온 후 next()호출시 실행 오류발생]
    // next()메소드 호출시마다 객체 하나 씩 꺼내온다
    // 만약 컬렉션에 꺼내올 객체가 없는데 next()를
    // 호출 한다면 예외 발생
    //it.next(); //[x]
    System.out.println("반복기로 꺼내온 후 객체 수 : " + set.size());
    System.out.println("반복기로 꺼내온 후 isEmpty : " + set.isEmpty());
    
    /*
	   	확장 for문: 배열이나 컬렉션에 저장된 값(객체)을 꺼내올때 사용하는  for문의 확장형
	   	형식]
	   	for(자료형 객체를담을변수 : 배열명이나 혹은 컬렉션명){

	   	}
    */
    String[] mountains = {"비슬산", "덕유산", "태백산", "속리산"};
    for(String mountain : mountains) {
      System.out.println(mountain);
    }
    System.out.println("[확장 for문 사용]");
    for(Object obj : set) {
      if(obj instanceof String) {
        System.out.println("String타입 : " + obj);
      } else if(obj instanceof LocalDate) {
        System.out.println("LocalDate타입 : " + obj);
      } else if(obj instanceof Integer) {
        System.out.println("Integer타입 : " + obj);
      } else if(obj instanceof Student) {
        System.out.println("Student타입 : " + ((Student)obj).getStudent());
      }
    }
    //1-7]객체저장 여부:boolean contains(Object e)
    System.out.println(set.contains(stuObj));
    System.out.println(set.contains("ICT"));

    //1-8]삭제:boolean remove(Object e)
    System.out.println(set.remove(strObj1));
    System.out.println(set.remove(strObj1)); //중복삭제불가
    System.out.println("삭제 후 객체 수 : " + set.size());
    //1-9]전체 삭제 :boolean removeAll(Collection c)
    //set.removeAll(set);
    // =
    set.clear();
    System.out.println("전체삭제 후 객체 수 : " + set.size());

    //2]<?>타입 파라미터 사용- 해당 타입(?)만 저장 가능.
    //  즉, 컴파일시 타입 체크 가능(타입 안정성:Type Safety)
    //  HashSet<Student> set2 = new HashSet<Student>();
    //  HashSet<Student> 제너릭 타입(제너릭 클래스)
    HashSet<Student> set2 = new HashSet<>();
    //set2.add(lDate); //[x] 타입 파라미터에 지정한 타입만 저장 가능
    //2-1] 컬렉션에 저장할 Student객체들 생성
    Student stu1 = new Student("가길동", 20, "서초동", "2026학번");
    Student stu2 = new Student("나길동", 25, "대화동", "2021학번");
    Student stu3 = new Student("다길동", 28, "청담동", "2020학번");
    Student stu4 = new Student("라길동", 30, "성수동", "2015학번");
    Student stu5 = new Student("마길동", 50, "논현동", "2000학번");
    //2-2] 객체 저장
    set2.add(stu1);
    set2.add(stu2);
    set2.add(stu3);
    set2.add(stu4);
    set2.add(stu5);
    //2-3] 객체 꺼내오기
    System.out.println("[반복기 사용]");
    Iterator<Student> it2 = set2.iterator();
    while (it2.hasNext()) {
      //한번 반복시마다 next()한번 호출
      //Student st = it2.next();
      //st.printStudent();

      //[x] 런타임 에러 (next() 여러번 호출하니까)
      //System.out.println(String.format(
      //    "[이름 : %s 나이 : %s 사는곳 : %s 학번 : %s]",
      //    it2.next().name,
      //    it2.next().age,
      //    it2.next().addr,
      //    it2.next().stNumber
      //    ));

      Student st = it2.next();
      System.out.println(String.format(
          "[이름 : %s 나이 : %s 사는곳 : %s 학번 : %s]",
          st.name,
          st.age,
          st.addr,
          st.stNumber
          ));
    }//while

    System.out.println("[확장 for문 사용]");
    for (Student st : set2) {
      st.printStudent();
    }

    //2-4] 저장 여부
    System.out.println(set2.contains(stu1));
    System.out.println(set2.contains(new Student()));

    //2-5] 삭제
    //set2.remove(stu1); //주소로 특정개체 삭제
    //set2.clear(); //전체 삭제
    //System.out.println("[삭제 후]");
    //for (Student st : set2) {
    //  st.printStudent();
    //}
    Scanner sc = new Scanner(System.in);
    System.out.println("검색할 이름 : ");
    String searchName = sc.nextLine().trim();
    /*문]컬렉션 set2에 저장된 객체를 이름으로 검색하자.
		     있는 이름으로 검색해 보고
	       없는 이름으로 검색해 보자.
	       있으면 해당 학생의 정보를 출력하고
	       없으면 “해당 학생이 없어요“라는 메시지 출력]
    */
    boolean inExist = false;
    for (Student st : set2) {
      if(searchName.equals(st.name)) {
        st.printStudent();
        inExist = true;
        break;
      }
    }//while
    if(!inExist) {
      System.out.println("해당 학생이 없어요");
    }



  }///main
}///class
