package se.vetlims.backend.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("PRIVATE")
public class PrivateCustomer extends Customer {

    private String firstName;
    private String lastName;
    private String personalIdentityNumber;

    protected PrivateCustomer() { }

    public PrivateCustomer(String firstName, String lastName, String personalIdentityNumber,
                           String email, String phone, String street,
                           String postalCode, String city, String country) {
        super(email, phone, street, postalCode, city, country);
        this.firstName = firstName;
        this.lastName = lastName;
        this.personalIdentityNumber = personalIdentityNumber;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPersonalIdentityNumber() { return personalIdentityNumber; }
}