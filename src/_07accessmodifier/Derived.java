package _07accessmodifier;

public class Derived extends Super {
  void access() {
    //privateMethod(); //[x] is not visible
    packageMethod();
    protectedMethod();
    publicMethod();
  }
}///class
