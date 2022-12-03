package cz.cvut.fit.tjv.CDJizdenky.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.Collection;
import java.util.Date;

/**
 * Domain type Customer. Its primary key is customerID (natural key: Integer).
 */
@Entity
@Table(name = "customers")
public class Customer implements DomainEntity<Long> {
    /* Primary key of a customer */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long customerID;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "birth_date")
    private Date birthDate;

    @Column(name = "discount")
    private boolean discount;

    @OneToMany(mappedBy = "travellingCustomer")
    private Collection<Ticket> myTickets;

    public Customer(Long customerID, String firstName, String lastName, Date birthDate, boolean discount) {
        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.discount = discount;
    }

    public Customer(String firstName, String lastName, Date birthDate, boolean discount) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.birthDate = birthDate;
        this.discount = discount;
    }

    public Customer(){
    }


    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public boolean isDiscount() {
        return discount;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public void setDiscount(boolean discount) {
        this.discount = discount;
    }

    public Collection<Ticket> getMyTickets() {
        return myTickets;
    }

    public void setMyTickets(Collection<Ticket> myTickets) {
        this.myTickets = myTickets;
    }

    @JsonIgnore
    public Long getID() {
        return customerID;
    }

    public boolean equals(Object o)
    {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Customer customer = (Customer) o;
        return getID() != null ? getID().equals(customer.getID()) : customer.getID() == null;
    }

    public int hashCode() {
        return getID() != null ? getID().hashCode() : 0;
    }
}
