/*Java program to add 2 matrix of size N.*/


package mat_1;

import java.util.Scanner;

public class matx{
 public static void main(String args[]){
  int i,j;
  System.out.print("Matrix size N = ");
  Scanner input_1 = new Scanner(System.in);
  int n = input_1.nextInt();

  int A[][] = new int[n][n];
  int B[][] = new int[n][n];
  int C[][] = new int[n][n];

  System.out.println("Matrix A");
  for(i=0; i<n; i++){
    for(j=0; j<n; j++){
      A[i][j] = input_1.nextInt();
    }
   System.out.println("\n");
  }

  System.out.println("Matrix B:");
  for(i=0; i<n; i++){
    for(j=0; j<n; j++){
      B[i][j] = input_1.nextInt();
    }
  System.out.println("\n");
  }

  System.out.println("Matx A: ");
  for(i=0; i<n; i++){
   for(j=0; j<n; j++){
     System.out.print("   "+A[i][j]);
   }
   System.out.println("\n");
  }

   System.out.println("Matx B:");
   for(i=0; i<n; i++){
     for(j=0; j<n; j++){
       System.out.print("   "+B[i][j]);
     }
    System.out.println("\n");
   }

   for(i=0; i<n; i++){
    for(j=0; j<n; j++){
       C[i][j] = A[i][j] + B[i][j];
      }
   }

  System.out.println("A+B = C ");
  for(i=0; i<n; i++){
    for(j=0; j<n; j++){
     System.out.print("   " + C[i][j]);
     }
   System.out.println("\n");
   }
 }// func end
}//end
