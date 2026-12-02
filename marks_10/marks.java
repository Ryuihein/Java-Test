/*10. Java prog to read marks of 3 sub. & convert
them to wrapper obj. & find mean, avg. */
package marks_10;

import java.util.Scanner;

public class marks{
 public static void main(String[] args){
  Scanner in_2 = new Scanner(System.in);
  System.out.println("Marks: 3 Sub. :");

  String s1 = in_2.next();
  String s2 = in_2.next();
  String s3 = in_2.next();

  int m1 = Integer.valueOf(s1);
  int m2 = Integer.valueOf(s2);
  int m3 = Integer.valueOf(s3);

  Integer total = m1+m2+m3;
  float avg = total/3; //implicit type CONVERT to float.
                       //TypeCast ≠ type Convert.

  System.out.println("Marks:\n Sub. 1 = " + m1 + "\n Sub. 2 = " + m2 + "\n Sub. 3 = " + m3);
  System.out.println("Total: " + total + "\nAvg: " + avg);
 }//end main
}//end class
