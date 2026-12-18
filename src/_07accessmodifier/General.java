package _07accessmodifier;

public class General {
  void access() {
    Super sup = new Super();
    //sup.privateMethod(); //[x] is not visible
    sup.packageMethod();
    sup.protectedMethod();
    sup.publicMethod();
  }
}///class
