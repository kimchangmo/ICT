package homework;

public class KimChangMo1201 {
  public static void main(String[] args) {
    int hongKorGrade = 98, hongEngGrade = 99, hongMathGrade = 67, hongTotal;
    int kimKorGrade = 99, kimEngGrade = 99, kimMathGrade = 99, kimTotal;
    int parkKorGrade = 56, parkEngGrade = 78, parkMathGrade = 45, parkTotal;
    float hongAvg, kimAvg, parkAvg;

    //총점
    hongTotal = hongKorGrade + hongEngGrade + hongMathGrade;
    kimTotal = kimKorGrade + kimEngGrade + kimMathGrade;
    parkTotal = parkKorGrade + parkEngGrade + parkMathGrade;

    //평균 점수
    hongAvg = hongTotal / 3.0F;
    kimAvg = kimTotal / 3.0F;
    parkAvg = parkTotal / 3.0F;

    System.out.println("============================================");
    System.out.printf("%-8s%-7s%-7s%-8s%-9s%s %n", "NAME", "KOR", "ENG", "MATH", "TOTAL", "AVG");
    System.out.println("============================================");
    System.out.printf("%-8s%-7s%-7s%-8s%-9s%.2f %n", "HONG", hongKorGrade, hongEngGrade, hongMathGrade, hongTotal, hongAvg);
    System.out.printf("%-8s%-7s%-7s%-8s%-9s%.2f %n", "KIM", kimKorGrade, kimEngGrade, kimMathGrade, kimTotal, kimAvg);
    System.out.printf("%-8s%-7s%-7s%-8s%-9s%.2f %n", "PARK", parkKorGrade, parkEngGrade, parkMathGrade, parkTotal, parkAvg);
    System.out.println("============================================");
  }////////main
}///////class
