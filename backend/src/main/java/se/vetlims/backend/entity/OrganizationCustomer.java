package se.vetlims.backend.entity;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ORGANIZATION")
public class OrganizationCustomer extends Customer {

    private String organizationName;
    private String organizationNumber;
    private String contactPerson;

    @Enumerated(EnumType.STRING)
    private OrganizationCategory category;

    protected OrganizationCustomer() { }

    public OrganizationCustomer(String organizationName, String organizationNumber,
                                String contactPerson, OrganizationCategory category,
                                String email, String phone, String street,
                                String postalCode, String city, String country) {
        super(email, phone, street, postalCode, city, country);
        this.organizationName = organizationName;
        this.organizationNumber = organizationNumber;
        this.contactPerson = contactPerson;
        this.category = category;
    }

    public String getOrganizationName() { return organizationName; }
    public String getOrganizationNumber() { return organizationNumber; }
    public String getContactPerson() { return contactPerson; }
    public OrganizationCategory getCategory() { return category; }
}