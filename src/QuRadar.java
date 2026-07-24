import javax.swing.text.html.Option;
import java.util.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
public class QuRadar {

    public List<Fine> fines = new ArrayList<>();
    public  List<Rule> rules ;
    public Map<String, Integer> violationCounts = new LinkedHashMap<>();

 public  QuRadar(List<Rule> rules) {

        this.rules = rules;
 }
 public Optional<Fine> processObservation(Observation observation) {
     List<Violation> violations = new ArrayList<>();
     for (Rule r : rules) {
         Optional<Violation> result = r.check(observation);
         if (result.isPresent()) {
             violations.add(result.get());
             violationCounts.merge(r.getName(), 1, Integer::sum);

         }
     }
     if (violations.isEmpty()) {
         return Optional.empty();
     }

     Fine fine = new Fine(observation.getPlateNumber(), violations);
     fines.add(fine);
     return Optional.of(fine);
 }
        public Map<String,Double> getAllPossibleFine(){
            Map<String,Double> result = new LinkedHashMap<>();
            for(Fine f : fines) {
                result.merge(f.getPlateNumber(),f.getTotalAmount(),Double::sum);
            }
            return result;
            }
    public Map<String,Integer> getViolationCounts(){
        return  violationCounts;
    }}