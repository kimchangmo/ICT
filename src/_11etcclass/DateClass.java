package _11etcclass;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;

public class DateClass {
  public static void main(String[] args) throws ParseException {
    /*
	  Date클래스 :
	   - 날짜 정보를 다루는 클래스로 대부분 Deprecated(더 이상 사용되지 않음)
	   - Date()기본 생성자나 Date(long date) 인자 생성자를 제외한
	     모든 생성자와 대부분의 메소드가  Deprecated됨.

	   - java.util패키지에 있음

	  Date클래스의 toString() 메소드도 메모리의 주소를 문자열로 반환하는 것이 아니라
	  저장된 날짜 데이타를 문자열로 반환되도록 오버라이딩 되었음.
	 */
    //[1. Date 클래스]
    Date today = new Date(); //기본 생성자 : 현재 날짜와 시간으로 초기화
    System.out.println(today);
    System.out.println(today.toString()); //toString() 오버라이딩 되어 있음
    //getYear() : Deprecated
    //그럼 getyear() 대신 뭐 써야돼? : Calendar클래스의 get()메소드 사용
    System.out.println("년도 : " + (today.getYear()+1900)); //getYear()은 1900년을 기준으로 한 연도를 반환함

    //<<long getTime()>>
    // ※1970년 1월 1일 0시 0분 0초부터 “특정 시점“까지 흘러온 시간을
    // 1000분 1초 단위로 반환
    // 영국에 있는 그리리치 천문대 기준
    // 우리나라는 9시간 빠름

    //Date(연, 월, 일, 시, 분, 초) 생성자 : Deprecated
    Date pastDay = new Date(1970-1900, 0, 1, 0, 0, 1); //1970년 1월 1일 0시 0분 1초
    long diff = pastDay.getTime();
    System.out.println(diff+9*60*60*1000); //1000

    //[2. Calendar 클래스]
    //2.1 Calendar타입 객체 얻기
    //Calendar cal = new Calendar(); //Calendar는 추상클래스라서 객체 생성 불가
    Calendar cal = Calendar.getInstance(); //정적 메소드를 통해 객체 얻기
    System.out.println(cal);
    System.out.println(cal.toString()); //toString() 오버라이딩 되어 있음
    //2.2 Calendar객체의 get()메소드로 날짜 정보 얻기
    System.out.print(" 년도 : " + cal.get(Calendar.YEAR));
    System.out.print(" 월 : " + (cal.get(Calendar.MONTH)+1)); //월은 0~11로 반환되므로 +1
    System.out.print(" 오전/오후 : " + (cal.get(Calendar.AM_PM) == 0 ? "오전" : "오후"));
    System.out.print(" 요일 : " + cal.get(Calendar.DAY_OF_WEEK)); //1(일요일)~7(토요일)
    System.out.print(" 시 : " + cal.get(Calendar.HOUR_OF_DAY));
    System.out.print(" 분 : " + cal.get(Calendar.MINUTE));
    System.out.print(" 초 : " + cal.get(Calendar.SECOND));

    //2.3 cal.getTime(); //Calendar객체를 Date객체로 변환
    System.out.println("\ncal.getTime() : " + cal.getTime());
    //2.4 void setTime(Date date); //특정 날짜 설정 첫번째
    cal.setTime(pastDay);
    System.out.println(cal);
    //2.5 void set(int,int, .... ) : 특정 날짜 설정 두번째
    //월 : 0->1월, 1->2월, ....... 11->12월
    cal.set(2027, 5, 18, 18, 20, 0); //2027년 6월 18일 18시 20분 0초
    //get으로 출력
    System.out.printf("%s-%s-%s %s %s:%s:%s%n",
        cal.get(Calendar.YEAR),
        (cal.get(Calendar.MONTH)+1),
        cal.get(Calendar.DATE),
        (cal.get(Calendar.AM_PM) == 0 ? "오전" : "오후"),
        cal.get(Calendar.HOUR),
        cal.get(Calendar.MINUTE),
        cal.get(Calendar.SECOND)
    );
    cal = Calendar.getInstance();
    //2.6 void add(int field, int amount) : 특정 날짜를 기준으로 날짜 계산(amount는 음수 또는 양수)
    cal.add(Calendar.YEAR, 1); //현재 날짜 기준으로 1년 후
    System.out.println(cal.getTime());
    cal.add(Calendar.YEAR, -1);
    System.out.println(cal.getTime());

    //[3.SimpleDateFormat클래스]
    // java.text 패키지에 있는 클래스
    // 날짜(Date) -> 특정 날짜 형식의 문자열(String)
    // 혹은
    // 날짜형식의 문자열(String) -> 날짜(Date) 로 파싱(parse)할 때 사용하는 클래스
    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd a HH:mm:ss");
    System.out.println("dateFormat = " + dateFormat); //오버라이딩이 되어있지 않음
    System.out.println("dateFormat.toString() = " + dateFormat.toString());

    //3.1 String format(Date d) : Date타입에 저장된 날짜 정보를
    //    SimpleDateFormat객체의 날짜 형식대로 변환해서 String으로 반환해주는 메소드
    //    Date -> String
    System.out.println("dateFormat.format(pastDay) = " + dateFormat.format(pastDay));
    System.out.println("dateFormat.format(today) = " + dateFormat.format(today));

    //3.2 void applyPattern(String) : 날짜 형식을 변경하는 메소드
    dateFormat.applyPattern("yyyy년 MM월 dd일 a EEEE hh시 mm분 ss초");
    System.out.println("dateFormat.format(today) = " + dateFormat.format(today));

    //3.3 Date parse(String):“날짜 형식의 문자열“을 해당 날짜 정보의 Date타입으로 반환
    //    String -> Date
    //    ※단,날짜 형식의 문자열이 SimpleDateFormat 날짜 패턴과 일치 해야 한다
    String pattern = "2027년 06월 18일 오후 금요일 06시 20분 00초";
    System.out.println(dateFormat.parse(pattern)); //Date타입으로 반환

    //3.4 String toPattern() : 날짜 패턴 얻기
    System.out.println(dateFormat.toPattern());

    //[4. LocalDate/LocalDateTime클래스]
    //JDK 9에서 도입한 날짜와 시간 관련 클래스로 불변(immutable) 객체이다

    //4.1 static LocalDate now() : 현재 날짜를 LocalDate타입으로 반환
    LocalDate localDate = LocalDate.now();
    System.out.println("localDate = " + localDate);
    LocalDateTime localDateTime = LocalDateTime.now();
    System.out.println("localDateTime = " + localDateTime);

    //4.2 static LocalDate of(int,int,int): 특정 날짜의 LocalDate  타입 객체 생성
    System.out.println("LocalDate.of() = " + LocalDate.of(2027, 6, 18));
    System.out.println("LocalDateTime.of() = " + LocalDateTime.of(2027, 6, 18, 18, 20, 0));

    //4.3 static LocalDate parse(String): 날짜 형식의 문자열을 LocalDate타입으로 변환
    //    String -> LocalDate
    //    ※날짜 형식의 문자열은 반드시 “년도4자리-월2자리-일2자리”
    //    그리고 -(대쉬)로 구분되야 한다
    // https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/format/DateTimeFormatter.html#ISO_LOCAL_DATE
    System.out.println("LocalDate.parse() = " + LocalDate.parse("2027-01-01"));
    System.out.println("LocalDate.parse() = " + LocalDate.parse("2027-01-01").getMonthValue()); //월만 추출
    //시분초 포함시: '2011-12-03T10:15:30' T는 대소문자 무관
    System.out.println("LocalDateTime.parse() = " + LocalDateTime.parse("2027-01-01T18:20:00"));
    System.out.println("LocalDateTime.parse() = " + LocalDateTime.parse("2027-01-01T18:20:00").getMonth().getValue()); //월만 추출

    //4.4 날짜 요소 가져오는 메소드들
    System.out.println("연도 : " + localDate.getYear());
    System.out.println("월(getMonth()) : " + localDate.getMonth()); //Month (enum)타입
    System.out.println("월 getMonth().name() : " + localDate.getMonth().name()); //String타입으로 반환
    System.out.println("월 getMonth().getValue() : " + localDate.getMonth().getValue()); //int타입으로 반환
    System.out.println("월 getMonthValue() : " + localDate.getMonthValue()); //int타입으로 반환
    System.out.println("일 getDayOfMonth() : " + localDate.getDayOfMonth()); //int타입으로 반환
    System.out.println("요일 getDayOfWeek() : " + localDate.getDayOfWeek()); //DayOfWeek (enum)타입
    System.out.println("요일 getDayOfWeek().name() : " + localDate.getDayOfWeek().name()); //String타입으로 반환
    //요일 getDayOfWeek().getValue() : 1(월요일)~7(일요일)
    System.out.println("요일 getDayOfWeek().getValue() : " + localDate.getDayOfWeek().getValue()); //int타입으로 반환
    System.out.println("시 getHour() : " + localDateTime.getHour()); //int타입으로 반환
    System.out.println("분 getMinute() : " + localDateTime.getMinute()); //int타입으로 반환
    System.out.println("초 getSecond() : " + localDateTime.getSecond()); //int타입으로 반환

    //4.5 날짜 계산하는 메소드
    //    계산된 새로운 LocalDate/LocalDateTime 객체 반환

    //1)plus/minus계열
    LocalDate plus10Days = localDate.plusDays(10); //현재 날짜 기준으로 10일 후
    System.out.println("10일 후 : " + plus10Days);
    System.out.println("현재 : " + localDate); //원본 객체는 불변(immutable)객체이므로 원본은 변하지 않음
    System.out.println(localDate.minusMonths(12));
    System.out.println(localDate.minus(1, ChronoUnit.YEARS)); //1년 전

    //2)with계열
    // 특정값으로 변경된 새로운 LocalDate/LocalDateTime 객체 반환
    System.out.println(localDate.withYear(2027));
    System.out.println(localDate.with(ChronoField.MONTH_OF_YEAR, 11)); //월만 11월로 변경

    //4.6 날짜와 시간 분리
    //toLocalDate():날짜,toLocalTime():시간 부분
    System.out.println("날짜 부분 : " + localDateTime.toLocalDate());
    System.out.println("시간 부분 : " + localDateTime.toLocalTime());

    //4.7 시간 설정이 안된 날짜에 특정 시각으로 설정하는 메소드
    //LocalDateTime 객체를 반환하는 메소드
    //LocalDateTime atTime()
    //LocalDate -> LocalDateTime변환
    System.out.println(localDate.atTime(18, 20, 0)); //시,분,초

    //<<DateTimeFormatter클래스>>
    // : 문자열로 포맷하거나, 문자열을 날짜/시간 객체로 파싱하는 데 사용하는 클래스
    //   static DateTimeFormatter ofPattern(String pattern)

    //   포맷터 객체 생성
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd a HH:mm:ss EEEE");

    //4.8 String format(DateTimeFormatter) : 날짜 정보를 포맷터 형식에 맞게 문자열로 변환
    // LocalDate -> String
    System.out.println("localDateTime.format(formatter) = " + localDateTime.format(formatter));

    //4.9 static LocalDate parse(String) : 날짜 형식의 문자열을 LocalDate객체로 변환
    // String -> LocalDate
    System.out.println(LocalDate.parse("2026-01-01"));
    // String -> LocalDateTime
    // ※날짜 형식의 문자열은 반드시 “년도4자리-월2자리-일2자리T시2자리:분2자리:초2자리”
    System.out.println(LocalDateTime.parse("2026-01-01T09:49:48"));

    //4.10 두 날짜 사이의 차이 계산:long ChronoUnit.enum타입.between()
    // between()는 ChronoUnit의 메소드
    // enum타입에 따라 시간/일/월/연등의 차이를 long으로 반환
    LocalDate nowDate = LocalDate.now();
    LocalDate endDate = LocalDate.of(2027, 6, 18);
    long days = ChronoUnit.DAYS.between(nowDate, endDate); //일수 차이
    System.out.println("수료일까지 남은 일수 : " + days + "일");
    long month = ChronoUnit.MONTHS.between(nowDate, endDate); //월 차이
    System.out.println("수료일까지 남은 월수 : " + month + "개월");

    //4.11 두 날짜 사이의 선후 관계:boolean isAfter/isBefore/isEqual()
    //LocalDate/LocalDateTime의 메소드
    LocalDate beforeDate = LocalDate.parse("2026-01-01");
    LocalDate afterDate = beforeDate.withDayOfMonth(2); //2026-01-02
    System.out.println(beforeDate.isBefore(afterDate)); //true
    System.out.println(beforeDate.isAfter(afterDate)); //false
    System.out.println(beforeDate.isEqual(afterDate)); //false
    //System.out.println(localDate.isEqual(LocalDateTime.now())); //[x]
    System.out.println(localDate.isEqual(LocalDateTime.now().toLocalDate())); //true

    //[Date -> LocalDate]
    //Date의 toInstant()로 Instant객체로 변환(JDK8에서 추가)
    //LocalDateTime으로 받고 싶으면 .toLocalDateTime() 사용

    //Date -> LocalDate
    LocalDate localDate1 = today.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    System.out.println(localDate1);
    LocalDateTime localDateTime1 = today.toInstant().atZone(ZoneId.of("Asia/Seoul")).toLocalDateTime();
    System.out.println(localDateTime1);

    //문)내가 그녀와 만난날이 2026-05-15일이다
    // 100일째 되는 날은?
    //LocalDate meetDate = LocalDate.parse("2026-05-15");
    // =
    LocalDate meetDate = LocalDate.of(2026, 5, 15);
    System.out.println("100일째 되는 날 : " + meetDate.plusDays(100));

  }///main
}///class
