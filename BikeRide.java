package Ride;

public class BikeRide {
    private String rideId;
    private int fare;
    private String destination;
    private Passenger ps;

    BikeRide(Passenger ps){
        this.ps=ps;
        setDestination(ps.getDestination());

    }

    public BikeRide(String rideId,int fare){
        this.setRideId("d234");
        this.setFare(200);
    }



    public BikeRide(){}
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
        this.fare=50;
        System.out.println("Ride started to :"+destination);
        System.out.println(fare);
    }
}
