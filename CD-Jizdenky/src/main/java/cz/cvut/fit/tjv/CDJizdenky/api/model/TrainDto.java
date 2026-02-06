package cz.cvut.fit.tjv.CDJizdenky.api.model;

public class TrainDto {
    private Long trainNumber;
    private String type;
    private String initialStation;
    private String finalStation;

    public Long getTrainNumber() {
        return trainNumber;
    }

    public void setTrainNumber(Long trainNumber) {
        this.trainNumber = trainNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getInitialStation() {
        return initialStation;
    }

    public void setInitialStation(String initialStation) {
        this.initialStation = initialStation;
    }

    public String getFinalStation() {
        return finalStation;
    }

    public void setFinalStation(String finalStation) {
        this.finalStation = finalStation;
    }
}
