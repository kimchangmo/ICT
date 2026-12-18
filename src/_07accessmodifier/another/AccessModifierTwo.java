package _07accessmodifier.another;

import _07accessmodifier.AccessModifierOne;

//AccessModifierOne의 멤버(변수, 메소드) 에 접근해보자
public class AccessModifierTwo {
  //import 필요
  //단, AccessModifierOne의 지정자가 public 이어야 한다
  AccessModifierOne one = new AccessModifierOne();

  //[멤버 메소드]
  void access() {
    //one.privateVar = 1004; //[x] is not visible
    //one.packageVar = 1004; //[x] is not visible
    one.publicVar = 1005;
    //one.privateMethod(); //[x] is not visible
    //one.packageMethod(); //[x] is not visible
    one.publicMethod();
    //import도 불가
    //PackageClass pack = new PackageClass();
  }
}
