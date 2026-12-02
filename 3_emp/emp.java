import java.util.Scanner;

class emp_sal{
 private int id; private String name; private double paym;

//declare vars
public  emp_sal(int id, String name, double paym){
 this.name = name; this.id = id; this.paym = paym;
}

public int getId(){ return id;}
public String getName(){ return name; }
public double getpaym(){ return paym; }

public void promotion(double per){ double inc = paym * per/100; paym += inc; }

@Override
public String toString(){return "Employee:\n" + "ID:" + id + "\nName: " + name + "\nPayment: $" + paym;}

public static void main(String[] args){
  emp_sal emp_1 = new emp_sal(67, "Nigga", 10);

  System.out.println("Employee_1: "+ emp_1);
  System.out.println("Promote Payment % by :");
  Scanner in_1 = new Scanner(System.in);
  double y = in_1.nextDouble();

  emp_1.promotion(y);
  System.out.println("Promoted Employee_1: " + emp_1);
  }
}// end class
