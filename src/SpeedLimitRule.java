import java.util.Optional;

public class SpeedLimitRule implements Rule {
    private CarType carType;
    private double maxSpeed;
    private double fee;


    public SpeedLimitRule(CarType carType, double maxSpeed, double fee){
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public  String getName(){
        return "speed limit ( "+carType+")";

}
    @Override
    public Optional<Violation> check (Observation observation)
    {
        if(observation.getCarType()==carType&&observation.getSpeed()>maxSpeed) {
            String description =
                    "speed of " + (int) observation.getSpeed() + "exceeded max allowed" + (int) maxSpeed;
            return Optional.of(new Violation(description, fee));

        }
        return  Optional.empty();
    }
}
