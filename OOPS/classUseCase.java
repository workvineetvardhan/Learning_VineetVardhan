package oops;

public class classUseCase {
    public static  void main(String arg[]){
       // Student s1=new Student("Vineet Vardhan", 01, 23, 126, "NSEC");
        Student s1=new Student();
       // Instance Variable : Default values  -> Heap Memonry 
       /*
        For Instance variable 
        Default  
        int -> 0
        Boolean -> False
        String -> null
       */
        System.out.println(s1.ID);
        // local Variable don't have default values   -> Stack Memory 
        int a;
        System.out.println(a); // Will Give you compile Time Error 
        
    }
}





class Student{
    // Member
    String name;
    int ID;
    int age;
    long rollNumber;
    String collegeName;
   
   // Empty Constructor 

   /*
     Rules for Constructor

     - Same name as class.
     - No return type (Not even void).
     - Automatically called during object creation.
     - Used to initialise an object.
     - It can also be overloaded.
     - It can't be manually called 
     - Constructor can't be inherited 
   
   */


    Student(){
    }
    Student(String name){
        this(name, 0, 0, 0, "Unknown");
    }
    Student(String name,int ID){
        this(name,ID,0,0,"Unknown");
    }

    Student(String name,int ID,int age){
        this(name,ID,age,0,"Unknown");
    }
    Student(String name,int ID,int age,int rollNumber){
        this(name,ID,age,rollNumber,"Unknown");
    }
 
    // Student(String name,int ID,int age,int rollNumber,String collegeName){
    //     this(name,ID,age,rollNumber,collegeName);
    // }






    // Constructor 
    Student(String name,int ID,int age,long rollNumber,String collegeName){
        this.name=name;
        this.ID=ID;
        this.age=age;
        this.rollNumber=rollNumber;
        this.collegeName=collegeName;
    }
    // Method 
    void print(){
        System.out.println("Name of the Student : "+name);
        System.out.println("ID of the Student : "+ID);
        System.out.println("Age of the Student : "+age);
        System.out.println("RollNumber of the Student : "+rollNumber);
        System.out.println("College Name of the Student : "+collegeName);
    }

}
