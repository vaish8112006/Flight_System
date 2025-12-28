package FlightSystem;

public interface PassengerInterface extends BaseFunctionalityInterface{
    public String getClassType();
    public void setClassType(String classType);
    public int getBags();
    public void setBags(int bags);
}
