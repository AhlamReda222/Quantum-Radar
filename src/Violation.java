public class Violation{
    private String description;
    private double fee;

    public  Violation(String description,
                      Double fee){
        this.description = description;
        this.fee = fee;
    }

    public String getDescription(){
        return description;
    }

    public  double getFee(){
        return  fee;
    }
}