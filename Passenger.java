package Ride;

public class Passenger {
private String destination;
private String rideTyp;
    private String rideId;
    private int fare;
private CarRide sr;
private BikeRide bk;

Passenger(CarRide sr){
    this.sr=sr;
setFare(sr.getFare());
    setRideId(sr.getRideId());
}
    Passenger(BikeRide bk){
        this.bk=bk;
        setFare(bk.getFare());
        setRideId(bk.getRideId());
    }

Passenger(String destination,String rideTyp){
    this.setDestination("tirupur");
    this.setRideTyp("car");
}




Passenger(){

}
    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getRideTyp() {
        return rideTyp;
    }

    public void setRideTyp(String rideTyp) {
        this.rideTyp = rideTyp;
    }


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
}
