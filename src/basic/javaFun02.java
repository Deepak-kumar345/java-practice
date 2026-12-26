package basic;

public class javaFun02 {

    static void student(String name){
        System.out.println("name = "+ name);
    }
    static void roll(int rollNo){
        System.out.println("roll = "+ rollNo);
    }
    static void section(char section){
        System.out.println("Section = "+ section);
    }
    static void phone(String phoneNo){
        System.out.println("Phone no = "+ phoneNo);
    }
    public static void main(String args[]){
        student("deep");
        roll(56);
        section('A');
        phone("8544008619");
    }
}
