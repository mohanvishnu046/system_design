package org.example;

import org.example.protoType.Address;
import org.example.protoType.Student;
import org.example.singleton.Instructor;
import org.example.singleton.Principal;
import org.example.singleton.Teacher;

public class Main {
    public static void main(String[] args) {

        // *********** prototype pattern *********
        Student st = new Student(1,"mohan", 123,new Address("123453","Bhimavaram","AP"));
        System.out.println("Original "+st);
        Student s1 = st.clone();
        s1.setName("vishnu");
        s1.getAddress().setState("TG");
        s1.getAddress().setCity("Hyderabad");
        System.out.println("clone "+s1);

        // ************* singleton *********
        // eager in singleton
        Teacher t = Teacher.getInstance();
        t.tech();

        // lazy singleton
        Principal p = Principal.getInstance();
        System.out.println(p);
        p.inspire();

        //It will use same object of p
        Principal p1 = Principal.getinstanceBySync();
        System.out.println(p1);
        p1.inspire();

        //It will use same object of p
        Principal p2 = Principal.getinstanceByDoubleLock();
        System.out.println(p2);
        p2.inspire();

        //Use Enum for singleton.
        Instructor in = Instructor.INSTANCE;
        in.instruct();
        in.instructorSchool();
        System.out.println(in.getSchool());
        in.setSchool("BHASHYAM SCHOOL");
        System.out.println(in.getSchool());
        in.instructorSchool();
    }
}