package cz.cvut.fit.tjv.CDJizdenky.domain;

import javax.persistence.*;
import java.util.*;

@Entity
@Table(name = "tickets")
public class Ticket implements DomainEntity<Long>{
    /* A primary key of a Ticket */
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long ticketNumber;

    @Column(name = "class")
    private Integer travelClass;

    @Column(name = "validity")
    private Date validity;

    @Column(name = "price")
    private Integer price;

    @Column(name = "start_station")
    private String startStation;

    @Column(name = "end_station")
    private String endStation;

    @ManyToOne
    @JoinColumn(name = "travelling_person")
    private Customer travellingCustomer;

    @ManyToMany
    @JoinTable(
            name = "train_ticket",
            joinColumns = @JoinColumn(name = "ticket_number"),
            inverseJoinColumns = @JoinColumn(name = "train_number")
    )
    private Set<Train> trains = new HashSet<>();

    public Ticket(Long ticketNumber, Integer travelClass, Date validity, Integer price, String startStation, String endStation, Customer travellingCustomer) {
        this.ticketNumber = ticketNumber;
        this.travelClass = travelClass;
        this.validity = validity;
        this.price = price;
        this.startStation = startStation;
        this.endStation = endStation;
        this.travellingCustomer = travellingCustomer;
    }

    public Ticket(Integer travelClass, Date validity, Integer price, String startStation, String endStation, Customer travellingCustomer) {
        this.travelClass = travelClass;
        this.validity = validity;
        this.price = price;
        this.startStation = startStation;
        this.endStation = endStation;
        this.travellingCustomer = travellingCustomer;
    }

    public Ticket(Long ticketNumber, Integer travelClass, Date validity, Integer price, String startStation, String endStation, Customer travellingCustomer, Set<Train> trains) {
        this.ticketNumber = ticketNumber;
        this.travelClass = travelClass;
        this.validity = validity;
        this.price = price;
        this.startStation = startStation;
        this.endStation = endStation;
        this.travellingCustomer = travellingCustomer;
        this.trains = trains;
    }

    public Ticket(){
    }

    public Integer getTravelClass() {
        return travelClass;
    }

    public Date getValidity() {
        return validity;
    }

    public Integer getPrice() {
        return price;
    }

    public String getStartStation() {
        return startStation;
    }

    public String getEndStation() {
        return endStation;
    }

    public Customer getTravellingCustomer() {
        return travellingCustomer;
    }

    public Set<Train> getTrains() {
        return trains;
    }

    public void setTicketNumber(Long ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public void setTravelClass(Integer travelClass) {
        this.travelClass = travelClass;
    }

    public void setValidity(Date validity) {
        this.validity = validity;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public void setStartStation(String startStation) {
        this.startStation = startStation;
    }

    public void setEndStation(String endStation) {
        this.endStation = endStation;
    }

    public void setTravellingCustomer(Customer travellingCustomer) {
        this.travellingCustomer = travellingCustomer;
    }

    public void addTrain(Train train)
    {
        trains.add(Objects.requireNonNull(train));
    }

    @Override
    public Long getID() {
        return ticketNumber;
    }

    public boolean equals(Object o)
    {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Ticket ticket = (Ticket) o;
        return getID() != null ? getID().equals(ticket.getID()) : ticket.getID() == null;
    }

    public int hashCode() {
        return getID() != null ? getID().hashCode() : 0;
    }
}
