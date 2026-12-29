package oops; 
/*
Kinds of methods
Default 
Abstract 
static 

*/
 interface BSE {
      default void display(){
        System.out.println("BSE");
      }
    
}
 interface NSE{
    default void display(){
        System.out.println("NSE");
      }

}

public class StockMultipleInheritance implements BSE,NSE {
    public static  void main(String arg[]){
        StockMultipleInheritance TataMoters=new StockMultipleInheritance();
        TataMoters.display();

    }
    public  void  display(){
        BSE.super.display();
    }
}
