package _10stringclass;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpression {
  public static void main(String[] args) {
    //※어떤 문자열이 특정 Pattern을 갖는지 판단하거나 데이타를
    // 추출할때 정규 표현식(문자열)을 사용한다.
    //1. Pattern 객체 생성(패턴 문자열 지정)
    //Pattern문자는 사용안했지만 hello 도 하나의 Pattern 문자열이다.
    //Pattern pattern = Pattern.compile("Hello");
    //System.out.println("pattern = " + pattern); //Pattern 문자열 출력
    //2. Matcher 객체 생성(패턴 으로 검사할 문자열 지정)
    //Matcher matcher = pattern.matcher("Hi Hello");
    //3. Matcher 객체 로 패턴 검사
    //일치하는지 matcher.matches()로 판단. 일치하면 true
    //System.out.println("matcher.matches() = " + matcher.matches());

    Scanner sc = new Scanner(System.in);
    //이메일 체크용 패턴 문자열
    String regex = "[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}";
    // =
    //String regex = "\\w+@\\w+\\.\\p{Alpha}{2,}";

    //[패턴 검사 1-boolean Matcher객체.matches()]
    //1.Pattern객체 생성 : Pattern Pattern.compile(String "정규표현식",int flag)
    Pattern pattern = Pattern.compile(regex);
    //2. matcher객체 생성(패턴 으로 검사할 문자열 지정)
    System.out.println("이메일 입력");
    String email = sc.nextLine();
    Matcher matcher = pattern.matcher(email);
    //3. Matcher 객체의 matches 로 패턴 검사
    System.out.println(matcher.matches() ? "이메일 형식이다." : "이메일형식이 아니다.");

    System.out.println("<< Pattern객체의 주요 메소드 >>");
    //1)static Pattern compile(String "정규표현식"[,int flag]):Pattern객체 반환
    //2)Match matcher():Matcher객체 반환
    //3)String pattern():정규 표현식(문자열) 반환
    System.out.println(pattern.toString());
    System.out.println(pattern); //toString() 패턴 문자열을 반환하도록 오버라이딩
    System.out.println(pattern.pattern()); //pattern() 정규 표현식(문자열) 반환

    System.out.println("<< Matcher객체의 주요 메소드 >>");
    //1)boolean matches():문자열이 패턴과 일치하는지 판단
    pattern = Pattern.compile("[0-9]{3}-[0-9]{4}");
    matcher = pattern.matcher("010-1234");
    System.out.println(matcher.matches());
    matcher = pattern.matcher("나의 전번은 123-4567입니다");
    System.out.println(matcher.matches());

    //2)boolean find():검사할 전체 문자열 안에 패턴이 부분적으로라도 존재하면 true.
    //                 주로 group()함수와 함께 사용한다.
    System.out.println(matcher.find());
    pattern = Pattern.compile("[0-9]+");
    matcher = pattern.matcher("A1BC23EFGH456X");
    while (matcher.find()) { //문자열에서 패턴과 일치하는 문자열 만나면 true반환
      //패턴과 일치하는 문자열 group()로 반환
      System.out.printf("matcher.find() : %s%n", matcher.group());
    }//while

    //3)String group([int 그룹번호])
    // 매칭된 문자열을 반환(with find()).
    // 또한
    // () 패턴문자로 그룹핑한 문자열을 추출할때도 사용한다

    // 연도는 제외하고 월/일만 추출
    pattern = Pattern.compile("\\d{4}-([0-9]{2})-(\\d{2})");
    matcher = pattern.matcher("2026-12-11");
    // ※ group()은 항상 find()나 matches()가
    // "true(매치된 거 찾은 경우)일때만" 사용
    //System.out.println(matcher.group());//[x]No match found
    System.out.println("matcher.matches():"+matcher.matches());
    System.out.println("[matches() -> find()]");
    // 문자열 전체가 패턴과 일치함으로 matches()사용 가능
    if(matcher.matches()) {//매칭된게 있는 경우
      System.out.println(matcher.group()); //패턴과 일치하는 전체문자열
      System.out.println(matcher.group(0)); //패턴과 일치하는 전체문자열
      //패턴 문자열에서 ()로 그룹지정시 그룹번호는 1부터 시작
      System.out.println(matcher.group(1)); //월
      System.out.println(matcher.group(2)); //일
    }

    //4)int groupCount() : 그룹의 수 반환
    matcher = pattern.matcher("수강 종료일은 2027-06-18일 입니다");
    System.out.println("그룹 수 : " + matcher.groupCount());
    if (matcher.find()) {
      for (int i = 1; i <= matcher.groupCount(); i++) {
        System.out.println(matcher.group(i));
      }
    }

    //matcher커서 초기화
    //matcher.reset();
    // matches() 실행 후 전체 문자열 끝에 커서 위치
    // 그 이후 find()시 문자열이 없음으로 false
    //※ matches() -> find()
    System.out.println(matcher.find()); //false

    System.out.println("[find() -> matches()]");
    // ※ find() -> matches()
    // matches()는 커서 위치에 상관없이 전체 문자열 검사
    matcher = pattern.matcher("2026-12-11");
    // 문자열 전체가 패턴과 일치함으로 matches()사용 가능
    if(matcher.matches()) {//매칭된게 있는 경우
      System.out.println(matcher.group()); //패턴과 일치하는 전체문자열
      System.out.println(matcher.group(0)); //패턴과 일치하는 전체문자열
      //패턴 문자열에서 ()로 그룹지정시 그룹번호는 1부터 시작
      System.out.println(matcher.group(1)); //월
      System.out.println(matcher.group(2)); //일
    }

    String target = ",가길동:20살,나길동:25살,다길동:30살";
    //그룹에 이름 지정 : (?<그룹이름>패턴)
    // - (?<그룹이름>패턴)
    // - 그룹명은 알파벳 과 숫자(숫자로 시작 불가)
    // - 그룹번호보다 확장성이 좋다 (()추가시 그룹번호가 재 지정됨)
    // - 그룹명 지정하더라도 그룹번호로도 추출가능
    pattern = Pattern.compile("(?<name>[가-힣]{2,}):(?<age>[0-9]{1,3})");
    matcher = pattern.matcher(target);
    while (matcher.find()) {
      System.out.println(String.format("이름 : %s", matcher.group("name")));
      System.out.println(String.format("나이 : %s", matcher.group("age")));
    }
    //[패턴 검사 2-Pattern의 static boolean matches()]
    // 내부적으로 패턴 컴파일 + 매칭을 한번에 수행
    // 단,매번 패턴을 새로 컴파일하므로 반복 검사에는 비효율적이다
    System.out.println(Pattern.matches(regex, email) ? "이메일 형식" : "이메일 형식 아님");
    //[패턴 검사 2 - String의 boolean matches()]
    System.out.println(email.matches(regex) ? "이메일 형식" : "이메일 형식 아님");

    //[정규 표현식의 동작 방식을 변경하는 플래그]
    //static Pattern compile(String "정규표현식",int flags)

    //1.대소문자 무시 : pattern.CASE_INSENSITIVE
    //pattern = Pattern.compile("HELLO"); //false
    System.out.println("[1. Pattern.CASE_INSENSITIVE]");
    pattern = Pattern.compile("HELLO", Pattern.CASE_INSENSITIVE);
    System.out.println(pattern.matcher("hello").matches());

    //2.여러 라인에서 패턴 찾기:Pattern.MULTILINE
    //Pattern.MULTILINE플래그는 ^ 나 $ 패턴문자가 포함된 경우에만 사용
    //^가 문자열 전체가 아니라 각 라인의 시작을 의미하게 된다
    System.out.println("[2. Pattern.MULTILINE]");
    String multiline = """
        JAVA
        PYTHON
        SPRING
        PYTHON
        """;
    //pattern = Pattern.compile("PYTHON");
    //PYTHON으로 시작하는 문자열
    //pattern = Pattern.compile("^PYTHON");
    //PYTHON으로 시작하는 라인 찾기
    pattern = Pattern.compile("^PYTHON", Pattern.MULTILINE);
    matcher = pattern.matcher(multiline);

    while (matcher.find()) {
      System.out.println(matcher.group());
    }

    //3. . (DOT) 패턴 문자에 \n이 포함되도록 지정 : Pattern.DOTALL
    System.out.println("[3. Pattern.DOTALL]");
    String dotAll = "JAVA\nPYTHON";
    //pattern = Pattern.compile("JAVA.*PYTHON"); //패턴문자인 .(dot)는 \n이 해당되지 않는다
    pattern = Pattern.compile("JAVA.*PYTHON", Pattern.DOTALL); //. (DOT) 패턴 문자에 \n이 포함되도록 지정
    System.out.println(pattern.matcher(dotAll).matches());
    // 플래그는 |(파이프라인) 으로 조합 할 수 있다
    // \n을 포함시키고, 대소문자도 무시
    System.out.println("[4. | 으로 플래그 조합]");
    pattern = Pattern.compile("JAVA.*PYTHON", Pattern.DOTALL | Pattern.CASE_INSENSITIVE);
    System.out.println(pattern.matcher("java\npython").matches());

    String value = "2005-04-30 17:16:14 95 45.114.2.130 200 TCP_MISS 2222 404 GET http images.netmechanic.com /images/webtools/webmaster_tools.gif - - DIRECT images.netmechanic.com image/gif Mozilla/4.0 (compatible; MSIE 6.0; Windows NT 5.0; CAWORLD2k4; .NET CLR 1.1.4322; .NET CLR 1.0.3705) PROXIED Computers/Internet - 192.16.170.44 SG-HTTP-Service - none -";
    //문]위 로그에서 아이피(45.114.2.130),응답코드(200),캐시결과(TCP_MISS), HTTP메소드(GET)를 정규 표현식을 이용하여 추출하여라.
    //   정보)
    //   아이피는 한 자리가 0~255 사이, 응답코드는 3자리, HTTP메소드는 3자리 이상이다
    //   캐시결과는 3자리_4자리로 하자
    System.out.println("[문제]");

    pattern = Pattern.compile(" +([0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}) +");
    matcher = pattern.matcher(value);
    while (matcher.find()) {
      System.out.println("아이피 : " + matcher.group().trim()); //패턴과 일치하는 전체문자열
    }

    pattern = Pattern.compile(" +[0-9]{3} +");
    matcher = pattern.matcher(value);
    while (matcher.find()) {
      System.out.println("응답코드 : " + matcher.group().trim());
    }

    pattern = Pattern.compile(" +([A-Z]{3}_[A-Z]{4}) +");
    matcher = pattern.matcher(value);
    while (matcher.find()) {
      System.out.println("캐시결과 : " + matcher.group().trim());
    }

    pattern = Pattern.compile(" +([A-Z]+ [a-z]+ [a-z]+\\.[a-z]+\\.[a-z]+) +");
    matcher = pattern.matcher(value);
    while (matcher.find()) {
      System.out.println("HTTP메소드 : " + matcher.group().trim());
    }

    // .*? = 0개 이상의 임의의 문자(공백 포함)와 일치, ?는 최소 매칭
    // << .* 와 .*?의 차이점 >>
    // - .* 는 가능한 많은 문자열과 매칭 후 뒤의 패턴을 찾음(최대 매칭)
    // - .*? 는 뒤의 패턴이 나타나는 가장 가까운 지점까지만 적용
    System.out.println("[.* versus .*?]");
    //첫번째 나타나는 숫자 찾기
    value = "A 200 B 404 C 500 D 200 E 404 F 500";

    pattern = Pattern.compile(".*(\\d{3})");
    matcher = pattern.matcher(value);
    if (matcher.find()) {
      System.out.println(".*로 찾기 : " + matcher.group(1)); //최초 나타나는 3자리 숫자
    }

    pattern = Pattern.compile(".*?(\\d{3})");
    matcher = pattern.matcher(value);
    if (matcher.find()) {
    System.out.println(".*?로 찾기 : " + matcher.group(1));
    }

    regex = ".*?(?<ip>[0-9]{1,3}\\.[0-9]{1,3}4\\.[0-9]{1,3}\\.[0-9]{1,3})\s(?<code>\\d{3}) (?<cash>[A-Z]{3}_[A-Z]{4}).*?(?<method>[A-Z]{3,}).*";
    pattern = Pattern.compile(regex);
    matcher = pattern.matcher(value);
    //System.out.println(matcher.matches() ? "정규표현식과 일치" : "정규표현식과 불일치");
    if (matcher.matches()) {
      System.out.printf("아이피 : %s, 응답코드 : %s, 캐시결과 : %s, 메소드 : %s%n",
          matcher.group("ip"),
          matcher.group("code"),
          matcher.group("cash"),
          matcher.group("method")
      );
      //System.out.println("아이피 : " + matcher.group("ip"));
      //System.out.println("응답코드 : " + matcher.group("code"));
      //System.out.println("캐시결과 : " + matcher.group("cash"));
      //System.out.println("HTTP메소드 : " + matcher.group("method"));
    }

  }///main
}///class
