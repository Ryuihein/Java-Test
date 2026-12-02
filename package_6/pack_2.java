/* 6. Develop a Java program to create a package named mypack and import
& implement it in a suitable  class.*/


package package_6;

public class pack_2{
 public static void main(String[] args){
  pack_1 obj = new pack_1();
  obj.display();
  int res = obj.add(67,69);
  System.out.println("Sum: " + res);
 }
}
