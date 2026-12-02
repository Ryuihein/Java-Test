/*  7. Java program to raise a custom exception(user-defined exception)
for divisionby zero using try, catch, throw and finally.*/

package error_7;

class error{
 public void main(String[] args){
  int a = 69; int b = 0;

  System.out.println("Error Prog:\n A = 69 , B = 0 :");

  try{ float div = a/b; }
  catch(ArithmeticException error){
    System.out.println("Div. Error: B = 0\n");
    System.out.println("Updating B = 2..."); b = 2;
  } //error catch

  float div = (float) a/b;
  System.out.println("A/B = " + div);

 }//end main
}//end class
