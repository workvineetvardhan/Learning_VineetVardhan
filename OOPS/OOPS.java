package OOPS;

public class OOPS {
    public static void main(String arg[]){
        /*
        OOPs 

        OOPS( Encapsulation, Inheritance ,Abstraction, Polymorphism)
        Constructor and its usage 
        this and super keyword with examples
        Exception Handling ( this includes how to create and use custom exception class)
        - Encapsulation (Binding methods and members)
        - Inheritance   (Taking methods and variable access in the child class)
        - Abstraction   (Hiding implementation details and just showing the "what" not "how")
        - Polymorphism  (Many form of one thing)    
        */




        
        
    }
}
class Bank{
    // What are some of the class Stucture which will satisfy the entire OOPS Concepts

    

    private int accountNumber;
    String accountHoldersName;
    String TypeOfAccount;
    

    Bank(){
        
    }
    
    Bank(int accountNumber,String accountHoldersName,String TypeOfAccount){
        this.accountNumber=accountNumber;
        this.accountHoldersName=accountHoldersName;
        this.TypeOfAccount=TypeOfAccount;
    }
    // Adding Getter and Setter 
    

    public int getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

}
class WithdrawableAccount extends Bank{


    WithdrawableAccount(){

    }
     
}
class NonWithdrawableAccount extends  Bank{

}
