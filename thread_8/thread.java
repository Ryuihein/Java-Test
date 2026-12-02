/* 8. Java prog. to dev a Thread class constructe
use start() super() for threads.The Main & Child threads Should be
executed */

package thread_8;

class thread_1 extends Thread{

 public thread_1(String PID){
  super(PID); start(); }

 public void run(){
  System.out.println("Thread: " + Thread.currentThread().getName());

  try{Thread.sleep(1000);} //task.
  catch(InterruptedException error){
   System.out.println("Thread: " + Thread.currentThread().getName() + " Stopped.");
  }

 System.out.println("Thread: " + Thread.currentThread().getName() + " Done.");
 }//end run
}//end class


public class thread{
 public void main(String[] args){
  thread_1 PID_1 = new thread_1("u0_1000");

  for(int i=0; i<5; i++){
   System.out.println("Thread:" + i);

   try{Thread.sleep(500);}
   catch(InterruptedException error_1){
    System.out.println("Thread: Interruputed.\n");
   }

  }
  System.out.println("Thread: Completed!\n");
 }//end main
}//end class
