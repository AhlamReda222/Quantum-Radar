import java.time.LocalDate;

public class Observation {

    private String plateNumber;
    private LocalDate date;
    private CarType carType;
    private int speed;
    private SeatbeltStatus seatbeltStatus;


    public Observation(String plateNumber,
                       LocalDate date,
                       CarType carType,
                       int speed,
                       SeatbeltStatus seatbeltStatus)
    {
        this.plateNumber = plateNumber;
        this.date = date;
        this.carType = carType;
        this.speed = speed;
        this.seatbeltStatus = seatbeltStatus;
    }

    public String getPlateNumber(){
        return plateNumber;
    }

    public LocalDate getDate() {
        return date;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getSpeed(){
        return speed;
    }

    public boolean isSeatbeltFastened() {
        return seatbeltStatus == SeatbeltStatus.FASTENED;
    }
}
