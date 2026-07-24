import java.lang.reflect.Array;
import java.util.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        List<Rule> rules = Arrays.asList(
                new SeatbeltRule(100),
                new SpeedLimitRule(CarType.TRUCK,60,300),
                new SpeedLimitRule(CarType.PRIVATE,80,300)

        );
        QuRadar radar = new QuRadar(rules);

        List<Observation> observations = Arrays.asList( new Observation("ABC1234", LocalDate.now(), CarType.PRIVATE, 94, SeatbeltStatus.NOT_FASTENED),
                new Observation("XYZ5678", LocalDate.now(), CarType.TRUCK, 55,SeatbeltStatus.FASTENED),
                new Observation("TRK9999", LocalDate.now(), CarType.TRUCK, 70, SeatbeltStatus.FASTENED),
                new Observation("BUS0001", LocalDate.now(), CarType.BUS, 40, SeatbeltStatus.NOT_FASTENED)
        );

        for(Observation obs:observations) {
            Optional<Fine> fine = radar.processObservation(obs);
            fine.ifPresent((Fine::print));
        }
        System.out.println();
        System.out.println("All possible fines");
        Map<String,Double> allFines = radar.getAllPossibleFine();
        for(Map.Entry<String,Double> entry : allFines.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue() + " EGP ");
        }
        System.out.println();
        System.out.println("Violated rules count:");
        Map<String, Integer> counts = radar.getViolationCounts();
        for(Map.Entry<String, Integer> entry : counts.entrySet()){
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        }
    }
