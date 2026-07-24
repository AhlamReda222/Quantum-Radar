import java.util.List;

public class Fine {
    private String plateNumber;
    private List<Violation> violationList;

    public Fine(String plateNumber,
                List<Violation> violationList)
    {
        this.plateNumber = plateNumber;
        this.violationList = violationList;
    }
    public String getPlateNumber(){
        return plateNumber;
    }
    public List<Violation> getViolationList(){
        return violationList;
    }

    public double getTotalAmount(){
        double total = 0;
        for ( Violation v : violationList)
        {
            total+=v.getFee();
        }
        return total;
    }
     public void print(){
        System.out.println("traffic for car " + plateNumber);
        System.out.println("total amount " + (int) getTotalAmount() + "EGP");
        System.out.println("Violations: ");
        for(Violation v : violationList){
        System.out.println("- " + v.getDescription() + ":" + (int) v.getFee() + "EGP");
        }
     }

    }

