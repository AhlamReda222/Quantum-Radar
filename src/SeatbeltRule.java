import java.util.Optional;

public class SeatbeltRule implements Rule{
    private  double fee;

    public SeatbeltRule(double fee){
        this.fee = fee;
    }
    @Override
    public String getName()
    {
        return "SeatbeltRule";
    }
    @Override
    public Optional<Violation> check (Observation observation)
    {
        if(!observation.isSeatbeltFastened()) {
            return Optional.of(new Violation("seatable not fastned",fee));

        }
        return  Optional.empty();
    }

}
