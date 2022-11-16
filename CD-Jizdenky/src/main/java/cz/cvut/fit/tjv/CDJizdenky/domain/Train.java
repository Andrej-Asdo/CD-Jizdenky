package cz.cvut.fit.tjv.CDJizdenky.domain;

import javax.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "trains")
public class Train implements DomainEntity<Long>{
    /* Primary key of a train */
    @Id
    private Long trainNumber;

    @Column(name = "train_type")
    private String type;

    @Column(name = "initial_station")
    private String initialStation;

    @Column(name = "final_station")
    private String finalStation;

    @ManyToMany
    @JoinTable(
            name = "train_ticket",
            joinColumns = @JoinColumn(name = "train_number"),
            inverseJoinColumns = @JoinColumn(name = "ticket_number")
    )
    private Set<Ticket> tickets = new HashSet<>();

    public Train(Long trainNumber, String type, String initialStation, String finalStation) {
        this.trainNumber = trainNumber;
        this.type = type;
        this.initialStation = initialStation;
        this.finalStation = finalStation;
    }

    public Train(){
    }

    public String getType() {
        return type;
    }

    public String getInitialStation() {
        return initialStation;
    }

    public String getFinalStation() {
        return finalStation;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setInitialStation(String initialStation) {
        this.initialStation = initialStation;
    }

    public void setFinalStation(String finalStation) {
        this.finalStation = finalStation;
    }
    @Override
    public Long getID() {
        return trainNumber;
    }

    public boolean equals(Object o)
    {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;

        Train train = (Train) o;
        return getID() != null ? getID().equals(train.getID()) : train.getID() == null;
    }

    public int hashCode() {
        return getID() != null ? getID().hashCode() : 0;
    }
}
