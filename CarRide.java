package Ride;

public class CarRide {
    private String rideId;
    private int fare;
    private String destination;
    private Passenger ps;

    CarRide(Passenger ps){
        this.ps=ps;
        setDestination(ps.getDestination());

    }

    public CarRide(String rideId,int fare){
        this.setRideId("d234");
        this.setFare(100);
    }



   public CarRide(){}
    public String getRideId() {
        return rideId;
    }

    public void setRideId(String rideId) {
        this.rideId = rideId;
    }

    public int getFare() {
        return fare;
    }

    public void setFare(int fare) {
        this.fare = fare;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }
    public  void startRide(String destination){
        this.fare=100;
        System.out.println("Ride started to :"+destination);
        System.out.println(fare);
    }


}
