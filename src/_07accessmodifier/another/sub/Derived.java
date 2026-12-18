package _07accessmodifier.another.sub;

import _07accessmodifier.Super;

public class Derived extends Super {
  void access() {
    //privateMethod(); //[x] is not visible
    //packageMethod(); //[x] is not visible
    protectedMethod(); //패키지가 다르지만 상속관계가 있으니까 가능
    publicMethod();
  }
}///class
