/*9. Java prog. to use enum & store dep.
(ISE CSE ECE MECH).
use input name & diplay valueof() func.*/
package enum_9;

import java.util.Scanner;

enum dep_1{cse, ise, mech, ece} //enum vars.

class dep{
 public static void main(String[] args){
  Scanner in_1 = new Scanner(System.in);
  System.out.print("{cse, ise, mech, ece} Dep: ");
  String name = in_1.next();

  try{
   dep_1 dept = dep_1.valueOf(name);
   System.out.println("Selected: " +  dept);
  }
  catch(IllegalArgumentException error){
   System.out.println("N/A Option.\n");
  }
  in_1.close();
 }//end main
}//end class
