package org.example.singleton;

public enum Instructor {
    INSTANCE;

    public void instruct(){
        System.out.println("Instructor instructs students to work as given..!");
    }
    String school ="SASI";

    public String getSchool() {
        return school;
    }
    public void instructorSchool(){
        System.out.println("Instructor in school : "+school);
    }
    public void setSchool(String school) {
        this.school = school;
    }
}
