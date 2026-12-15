package OOPS;

public class classUseCase {
    public static  void main(String arg[]){
        Student s1=new Student("Vineet Vardhan", 01, 23, 126, "NSEC");
        s1.print();
        
    }
}


class Student{
    // Member
    String name;
    int ID;
    int age;
    long rollNumber;
    String collegeName;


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
