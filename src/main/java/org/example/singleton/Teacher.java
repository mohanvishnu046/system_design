package org.example.singleton;

public class Teacher {

    /*
    * 1. Eager initiation:
    * */
    public static Teacher instance =new Teacher();
    private Teacher(){

    }
    public static Teacher getInstance(){
        return instance;
    }

    public void tech(){
        System.out.println("From teacher class to teach...!");
    }
}
