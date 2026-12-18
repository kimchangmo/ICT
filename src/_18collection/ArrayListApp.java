package _18collection;

import _15inheritance.Student;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
 ArrayList : List(인터페이스)계열의 컬렉션 클래스
 - 중복 저장 가능
 - 순서 있게 저장
 - 데이타 꺼내올때: iterator()/확장 for문/get(index)
*/
public class ArrayListApp {
  public static void main(String[] args) {
    //1]List 계열 컬렉션 객체 생성(Raw Type)
    List list = new ArrayList();

    //1-1]객체 저장:add() 계열
		/*
			boolean add(Object element):계속 추가되면서 인덱스는 0부터 자동 부여
			boolean add(int index,Object element):계속 추가되면서 저장시
			                                      인덱스 위치 부여 할 수 있다.
			                                      인덱스번호 재배치됨.
		*/
    System.out.println(list.add("가산")); //인덱스 0번방에 저장
    list.add("나산"); //인덱스 1번방에 저장
    list.add("다산"); //인덱스 2번방에 저장
    //list.add(5, "라산"); //[x] 런타임 오류 : IndexOutOfBoundsException
    //※인덱스 지정시는 순차적으로 다음 인덱스를 지정하거나
    //기존에 존재하는 인덱스로 지정
    list.add(3, "라산"); //순차적 인덱스 지정
    list.add(list.size(), "마산"); //순차적 인덱스 지정
    list.add(2, "바산"); //기존 인덱스 지정
    System.out.println("중복 저장 전 객체 수 : " + list.size());
    //1-2] 중복저장 허용
    System.out.println(list.add("가산"));
    System.out.println("중복 저장 후 객체 수 : " + list.size());

    //1-3] 출력
    System.out.println("[일반 for문 사용]");
    for (int i = 0; i < list.size(); i++) {
      Object obj = list.get(i);
      System.out.println(obj);
    }
    System.out.println("[반복기 사용]");
    Iterator it = list.iterator();
    while (it.hasNext()) {
      Object obj = it.next();
      System.out.println(obj);
    }
    System.out.println("[확장 for문 사용]");
    for (Object o : list) {
      System.out.println(o);
    }

    /*1-4]특정 위치의 인덱스에 저장된 객체를 대체:
    	 set(int index,Object obj)
    	 특정 인덱스 위치에 새로운 객체(주소)가 저장이되고
    	 기존 객체(주소)는 삭제됨.
		*/
    list.set(5, "MASAN(SET)");
    System.out.println("[MASAN(SET)으로 대체 후]");
    for (Object o : list) {
      System.out.println(o);
    }

    list.add(5, "MASAN(ADD)");
    System.out.println("[MASAN(ADD)으로 추가 후]");
    for (Object o : list) {
      System.out.println(o);
    }

    //1-5] 검색
    System.out.println(list.contains("다산"));
    System.out.println(list.contains("아산"));

    //1-6]삭제
    //※삭제 후에는 자동으로 인덱스가 다시 부여된다
    //인스턴스(주소)로 삭제 : boolean remove(Object obj)
    //인덱스로 삭제:Object remove(int index) : 삭제된 객체(주소)를 반환
    Object obj = list.remove(1);
    System.out.println("삭제된 객체 : " + obj);
    System.out.println("[삭제 후]");
    for (Object o : list) {
      System.out.println(o);
    }
    //중복된 객체 삭제하기-인덱스가 빠른게 삭제된다
    //즉, 앞에 객체가 삭제됨
    list.remove("가산"); //주소로 삭제
    System.out.println("[중복된 객체 가산 삭제 후]");
    for (Object o : list) System.out.println(o);
    //전체 삭제:boolean removeAll(Collection <? > col) 혹은 void clear()
    //list.clear();
    //System.out.println("전체 삭제 후 : " + list.isEmpty());

    //1-7]객체의 인덱스 찾기 : int indexOf(Object)
    //    주소로 인덱스 찾을때 해당 주소가 없는 경우 -1 반환
    System.out.println("다산의 인덱스 : " + list.indexOf("다산"));

    //2] 타입 파라미터 지정 : <Student>
    List<Student> list2 = new ArrayList<>();

    //2-1] 컬렉션에 저장할 Student객체들 생성
    Student stu1 = new Student("가길동", 20, "서초동", "2026학번");
    Student stu2 = new Student("나길동", 25, "대화동", "2021학번");
    Student stu3 = new Student("다길동", 28, "청담동", "2020학번");
    Student stu4 = new Student("라길동", 30, "성수동", "2015학번");
    Student stu5 = new Student("마길동", 50, "논현동", "2000학번");

    //2-2] 객체 저장
    list2.add(stu1);
    list2.add(stu2);
    list2.add(stu3);
    list2.add(stu4);
    list2.add(stu5);
    list2.add(stu2); //두번째 객체 중복 저장
    System.out.println("[중복 저장 후]");
    for (Student st : list2) {
      st.printStudent();
    }//for
    list2.remove(stu2);
    System.out.println("[중복 저장 된 객체 주소로 삭제 후]");
    for (Student st : list2) {
      st.printStudent();
    }//for

    //2-3] 출력
    System.out.println("[일반 for문 사용]");
    for (int i = 0; i < list2.size(); i++) {
      list2.get(i).printStudent();
    }
    System.out.println("[반복기 사용]");
    Iterator<Student> it2 = list2.iterator();
    while (it2.hasNext()) {
      it2.next().printStudent();
    }
    System.out.println("[확장 for문 사용]");
    for (Student st : list2) {
      st.printStudent();
    }

    //2-4] 삭제
    //인덱스로 삭제]
    System.out.println("삭제된 학생의 이름 : " + list2.remove(2).name);

  }///main
}///class
