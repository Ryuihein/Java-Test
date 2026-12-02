/* 4. Java prog. main class shape with child class square , circle, &
triangle, with func draw() & erase() , and explain polymorphism.  */

package shape_4;

abstract class shape_4{ abstract void Draw(); abstract void Del(); }
//main class, with dunc draw & del


class circle extends shape_4{ //child class: overrides the draw & del func
 void Draw(){System.out.println("Draw: Circle");}
 void Del(){System.out.println("Del: Circle");}
}

class square extends shape_4{ //child class: overrides the draw & del fun
 void Draw(){System.out.println("Draw: Square");}
 void Del(){System.out.println("Del: Square");}
}

class triangle extends shape_4{ //child class: overrides the draw & del fun
 void Draw(){System.out.println("Draw: Triangle");}
 void Del(){System.out.println("Del: Triangle");}
}


public class shape{
 public void main(String[] args){
  shape_4 shapes[] = {new circle(), new square(), new triangle() };

    //classDT var   array
  for(shape_4 s :  shapes){ //for each loop
    s.Draw(); s.Del(); System.out.println("\n");
  }

 }//end main
}//end class
