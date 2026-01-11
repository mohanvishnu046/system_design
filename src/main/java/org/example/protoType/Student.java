package org.example.protoType;

public class Student implements Cloneable{
    /*
     * This a prototype pattern in object creation design pattern
     * Prototype pattern says:
     * Create new objects by copying existing ones rather than instantiating from scratch.
     * */
    private int id;
    private String name;
    private int rollNumber;
    private Address address;

    public Student() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Student(int id, String name, int rollNumber, Address address) {
        this.id = id;
        this.name = name;
        this.rollNumber = rollNumber;
        this.address = address;
    }

    @Override
    public Student clone() {
        try {
            Student clone = (Student) super.clone();
            clone.address = new Address(this.address);
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", rollNumber=" + rollNumber +
                ", address=" + address +
                '}';
    }
}
