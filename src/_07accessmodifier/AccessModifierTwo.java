package _07accessmodifier;
//AccessModifierOne의 멤버(변수, 메소드) 에 접근해보자
public class AccessModifierTwo {
  //import 할 필요 없다
  AccessModifierOne one = new AccessModifierOne();

  //[멤버 메소드]
  void access() {
    //one.privateVar = 1004; //[x] is not visible
    one.packageVar = 1004;
    one.publicVar = 1005;
    //one.privateMethod(); //[x] is not visible
    one.packageMethod();
    one.publicMethod();

    PackageClass pack = new PackageClass();
  }
}
