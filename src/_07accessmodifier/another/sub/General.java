package _07accessmodifier.another.sub;

import _07accessmodifier.Super;

public class General {
  void access() {
    Super sup = new Super();
    //sup.privateMethod(); //[x] is not visible
    //sup.packageMethod(); //[x] is not visible
    //sup.protectedMethod(); //상속관계가 없기때문에 패키지 다르면 안보임
    sup.publicMethod();
  }
}///class
