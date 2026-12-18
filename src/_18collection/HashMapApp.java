package _18collection;

import _15inheritance.Student;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/*
	HashMap : Map(인터페이스)계열의 컬렉션 클래스
	- key 와 value(객체)의 쌍으로 객체 저장
	- 키값은 중복이 안된다
	- 키값으로 검색하기 때문에 다른 컬렉션보다 검색 속도가 빠르다

	데이타 꺼내올때 :
	keySet() : Set<?>타입 반환
	get(키값) : 키값에 해당하는 value(객체)값 반환
	keys() : Enumeration<?>타입 반환 (Hashtable의 메소드)
	values() : Collection<?>타입 반환, value값만 반환
*/
public class HashMapApp {
  public static void main(String[] args) {
    //1] 컬렉션 객체 생성 - Raw Type
    Map map = new HashMap();

    //2]객체 저장 : Object put(키값,Value(객체)값);
    //              반환값(Value의 타입):키값으로 저장시 이전에 저장된 value(객체)
    //              이전에 저장된 value(객체)가 없을시 null
    System.out.println("\"name\"이라는 키로 이전에 저장된 객체(value) : " + map.put("name", "가길동"));
    map.put("age", 20); //오토박싱(Integer)
    map.put("gender", "남성");
    map.put("address", new String("서초동"));

    //3] 저장된 객체 수 : int size()
    System.out.println("저장된 객체 수 : " + map.size());

    //4] 동일 키로 객체 저장:
    //   기존 키값에 해당 하는 Value(객체)가 새로운 객체로 대체됨.
    System.out.println("\"name\"이라는 키로 이전에 저장된 객체(value) : " + map.put("name", "고길동"));
    System.out.println("동일 키로 객체 저장 후 객체 수 : " + map.size());

    //5] 출력
    //5-1] 키값을 알때 : Object get(키값)
    // 해당 키가 없을때 null 반환
    System.out.println("[키값을 알때]\n" + map.get("name"));
    System.out.println("[키가 없을때]\n" + map.get("username"));

    //getOrDefault() JDK8부터 추가
    System.out.println("[키값을 알때]\n" + map.getOrDefault("name", "키가 없어요"));
    System.out.println("[키가 없을때]\n" + map.getOrDefault("username", "키가 없어요"));

    //※"확장 for문"은 배열이나
    // 반복가능한(Iterable) 객체(Set 혹은 List)에만 적용가능
    //for (Object obj : map) {} //[x]

    //5-2]키값을 모를때
    //STEP1]Set<?> keySet()메소드 호출:키값들을 Set계열의 컬렉션 형태로 반환
    Set keys = map.keySet();
    //STEP2]STEP1에서 얻은 Set계열 컬렉션에 확장 for문 적용해서 키값 얻기
    for (Object key : keys) {
      //System.out.println("key : " + key);
      //STEP3]get(키값)으로 Value(객체)값 얻는다.
      Object value = map.get(key);
      System.out.println(String.format("key : %s, value : %s", key, value));
    }

    //5-3] Value만 얻어 올때 : values()
    Collection values = map.values();
    for (Object value : values) {
      System.out.println(String.format("value : %s", value));
    }

    //6]검색 : boolean containsKey(key) - 해당 키가 존재하면 true,아니면 false
    //         boolean containsValue(value) - 값이 존재하면 true,아니면 false
    System.out.println(map.containsKey("name")); //true
    System.out.println(map.containsKey("username")); //false
    System.out.println(map.containsValue("남성")); //true
    System.out.println(map.containsValue("여성")); //false

    //7] 삭제 : Object remove(키값) - 삭제된 키값에 해당하는 value(객체) 반환
    System.out.println("삭제된 객체 : " + map.remove("gender"));
    System.out.println("[삭제후 출력]");
    for (Object key : keys) {
      System.out.println(String.format("key : %s, value : %s", key, map.get(key)));
    }

    //전체 삭제 : removeAll()는 없음. clear()로 삭제
    map.clear();
    System.out.println("전체 삭제 후 객체 수 : " +  map.size());

    //타입 파라미터 지정(Generic Type)
    // - 타입 안정성(컴파일 시점에 타입 체크 가능)
    // - 형변환 불필요

    //Key는 String, Value는 Student
    Map<String, Student> genMap = new HashMap<>();

    //컬렉션에 저장할 Student객체들 생성
    Student stu1 = new Student("가길동", 20, "서초동", "2026학번");
    Student stu2 = new Student("나길동", 25, "대화동", "2021학번");
    Student stu3 = new Student("다길동", 28, "청담동", "2020학번");
    Student stu4 = new Student("라길동", 30, "성수동", "2015학번");
    Student stu5 = new Student("마길동", 50, "논현동", "2000학번");

    //객체 저장
    genMap.put("학생1", stu1);
    genMap.put("학생2", stu2);
    genMap.put("학생3", stu3);
    genMap.put("학생4", stu4);
    genMap.put("학생5", stu5);

    System.out.println("[키값을 알때]");
    System.out.println(genMap.get("학생1").getStudent());
    System.out.println("[키값을 모를때]");
    Set<String> kies = genMap.keySet();

    for (String key : kies) {
      Student stu = genMap.get(key);
      System.out.println(String.format("key : %s, value : %s", key, stu.getStudent()));
    }


  }///main
}///class
