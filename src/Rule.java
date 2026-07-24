import java.util.Optional;

public interface Rule {
    Optional<Violation> check(Observation obs);
    String getName();
}
