/*5. Java prog: interface with resizable methods, x & y that resizes a
obj. create a class rect that implemts the resizable interface & resize
funcs.*/

package size_5;

interface resize{ void resizeWidth(int x); void resizeHeight(int y); }
//interface - builds the basic funcs for usage

class rect implements resize{
 private int x,y;

 public rect(int x, int y){
  this.x = x; this.y = y; }

 public void resizeWidth(int w){ x = w;
   System.out.println("Width (x) resize: " + x); }

 public void resizeHeight(int h){ y = h;
  System.out.println("Height (y) resize: " + y); }

 public void display(){
  System.out.println("Rect. size:\n Width :" + x + "\n Height :" +y); }

}// end rect class

public class size{
 public void main(String[] args){
  rect sq = new rect(16,32); sq.display();

  System.out.println("\nResize: ");
  sq.resizeWidth(64); sq.resizeHeight(128);
  System.out.println("\n"); sq.display();
 }
}//class size
