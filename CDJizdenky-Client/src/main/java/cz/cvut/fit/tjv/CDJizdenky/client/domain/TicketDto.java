package cz.cvut.fit.tjv.CDJizdenky.client.domain;

import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class TicketDto {
    private Long ticketNumber;
    private Integer travelClass;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date validity;
    private Integer price;
    private String startStation;
    private String endStation;
    private Long customerId;

    private Set<Long> trains = new HashSet<>();

    public Long getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(Long ticketNumber) {
        this.ticketNumber = ticketNumber;
    }
    public Integer getTravelClass() {
        return travelClass;
    }

    public void setTravelClass(Integer travelClass) {
        this.travelClass = travelClass;
    }

    public Date getValidity() {
        return validity;
    }

    public void setValidity(Date validity) {
        this.validity = validity;
    }

    public Integer getPrice() {
        return price;
    }

    public void setPrice(Integer price) {
        this.price = price;
    }

    public String getStartStation() {
        return startStation;
    }

    public void setStartStation(String startStation) {
        this.startStation = startStation;
    }

    public String getEndStation() {
        return endStation;
    }

    public void setEndStation(String endStation) {
        this.endStation = endStation;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Set<Long> getTrains() {
        return trains;
    }

    public void setTrains(Set<Long> trains){
        this.trains = trains;
    }

    public void addTrain(Long trainNumber)
    {
        this.trains.add(trainNumber);
    }

    @Override
    public String toString() {
        return "TicketDto{" +
                "ticketNumber=" + ticketNumber +
                ", travelClass='" + travelClass + '\'' +
                ", validity='" + validity + '\'' +
                ", price=" + price + '\'' +
                ", startStation=" + startStation + '\'' +
                ", endStation=" + endStation + '\'' +
                ", customerId=" + customerId + '\'' +
                ", trains=" + trains + '\'' +
                '}';
    }
}
