/* 3.Java prog. for Storing Student data in a 1D array N size.
With var. USN, name,phone,& branch.*/

// !!! BUGGY CODE: LAST FOR LOOP IS BUGGY .
package USN_3;
import java.util.Scanner;

class Student{

 String name; String USN;
 String phone; String branch; // vars

 Student(String name, String USN, String phone, String branch){
  this.name = name; this.USN = USN;
  this.phone = phone; this.branch = branch;
 }

}

class usn{
 public void main(String[] args){
  Scanner in_1 = new Scanner(System.in);

  System.out.print("Enter No. of Students:  "); int n = in_1.nextInt();
  in_1.nextLine(); //removes extra enter

  Student students[] = new Student[n];

  for(int i=0; i<n; i++){
   System.out.println("Enter Data:" + (i+1) );
   System.out.print("USN: "); String USN = in_1.nextLine();
   System.out.print("Name: "); String name = in_1.nextLine();
   System.out.print("Phone: "); String phone = in_1.nextLine();
   System.out.print("Branch: "); String branch = in_1.nextLine();

   students[i] = new Student(USN,name,phone,branch);
  }

  System.out.println("\n→Student Details: ");

  for(Student st : students){ int o = 1;
    System.out.println("Student " + o + ":");
    System.out.println("USN :" + st.USN + "\nName:" + st.name);
    System.out.println("Phone:"+ st.phone + "\nBranch: " + st.branch);
    System.out.println("\n\n"); o++;
  }

  in_1.close(); //close IO

 }//end main
}//end class
