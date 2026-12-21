package oops;

public class Objects {
    public static void main(String[] args) {
        // int x=4;
        // int y=5;

        // Call By value  (Java)         (CPP Both)
        // Call By Reference 


        AddingTen number=new AddingTen(4,5);

        System.out.println(number.x+" , "+number.y);

        addTen(number);

        System.out.println(number.x+" , "+number.y);


        // System.out.println(x+", "+y);

        // addTen(x, y);
        // System.out.println(x+", "+y);



    }
    static void addTen(AddingTen n){
        n.x=n.x+10;
        n.y=n.y+10;
    }

}

class AddingTen{
    int x=4;
    int y=5;
    AddingTen(int x,int y){
        this.x=x;
        this.y=y;
    }
    // void AddTen(int x,int y){
    //     x=x+10;
    //     y=y+10;
    // }

}
