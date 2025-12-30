package Ride;

public class Main {
    public static void main(String args[]){
Passenger p1=new Passenger("tirupur","car");

Passenger p2=new Passenger();
p2.setRideTyp("bike");
p2.setDestination("cmb");

if(p1.getRideTyp().equals("car")){
CarRide car=new CarRide("d234",100);
car.startRide(p1.getDestination());


}
if(p2.getRideTyp().equals("bike")){
    BikeRide bk=new BikeRide();
bk.setRideId("462");
bk.setFare(50);
bk.startRide(p2.getDestination());
    p2.setRideId(bk.getRideId());
    p2.setFare(bk.getFare());
System.out.println(p2.getRideId());
    System.out.println(p2.getFare());
}




    }
}
