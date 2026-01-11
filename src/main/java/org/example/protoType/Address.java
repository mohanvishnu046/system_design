package org.example.protoType;

public class Address {

    private String phoneNumber;
    private String city;
    private String State;

    public Address(String phoneNumber, String city, String state) {
        this.phoneNumber = phoneNumber;
        this.city = city;
        State = state;
    }

    public Address(Address address) {
        this.city = address.city;
        this.State = address.State;
        this.phoneNumber = address.phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return State;
    }

    public void setState(String state) {
        State = state;
    }

    @Override
    public String toString() {
        return "Address{" +
                "phoneNumber='" + phoneNumber + '\'' +
                ", city='" + city + '\'' +
                ", State='" + State + '\'' +
                '}';
    }
}
