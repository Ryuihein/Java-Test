/*Java prog. stack class of 10 integers with suitable methods. with
Java main method to illustrate Stack operations.*/
package Stack_2;

import java.util.Stack;


public class stack{

int top = -1; int mem = 8;
int a[] = new int[mem];

void push(int x){
 
 if(top == mem-1){System.out.println("Heap:Stack Overflow.");
  System.exit(1);
 }

 a[++top] = x;

}//end func

int pop(){
 if(top==-1){
  System.out.println("Null Stack."); System.exit(1);
 }
return a[top--];

}//end func

public static void main(String[] args){
 stack D = new stack();
 D.push(69);
 D.push(67);
 D.push(1);
 D.push(2);
 D.push(3);
 D.push(4);
 D.push(5);
 D.push(6);
// D.push(7); pulls

System.out.println("Pop(): " + D.pop());
System.out.println("Pop(); " + D.pop());
System.out.println("Pop(): " + D.pop());

System.out.println("Stack: ");

for(int i = 0; i<D.top; i++){
 System.out.println(D.a[i]);
}

}// end main func


}// end class

