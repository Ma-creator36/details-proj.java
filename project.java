
// Problem Description Write a Java program
//  to simulate a ride-sharing system. Define
//  an abstract class Ride with fields for driver name, vehicle number, distance, 
//  and an abstract method calculateFare(). Create subclasses BikeRide and CarRide 
//  where fare is calculated as distance × 10 for bike rides
//   and distance × 20 for car rides. Read the ride type (bike or car)
//    and distance from the user, then display driver details, vehicle number, distance, and fare. 
//    Use encapsulation for driver/vehicle details and inheritance for ride types. 
//    Handle invalid ride types using a custom exception. Input Format: First line: Ride type (bike or car) Second line:
//     Distance in kilometers (double) Output Format: First line: Driver: <driverName> 
//     Second line: Vehicle No: <vehicleNumber> Third line: Distance: <distance> km 
//     Fourth line: Fare: ₹<calculated fare> Constraints: Distance > 0 Ride type = bike or car


import java.util.*;

abstract class Ride{
        private String driverName;
        private String vehicleNumber;
        private double distance;
        public Ride(String driverName,String vehicleNumber,double distance){
            this.driverName=driverName;
            this.vehicleNumber=vehicleNumber;
            this.distance=distance;
        }
        public String getDriverName(){
            return driverName;
        }
        public String getVehicleNumber(){
            return vehicleNumber;
        }
        public double getDistance(){
            return distance;
        }
        public abstract double calculateface();
     }
     
    class BikeRide extends Ride{
        public BikeRide(String driverName,String vehicleNumber,double distance){
            super(driverName,vehicleNumber,distance);
        }
        public double calculateface(){
            return getDistance() * 10;
        }
    }
    class CarRide extends Ride{
         public CarRide(String driverName,String vehicleNumber,double distance){
            super(driverName,vehicleNumber,distance);
        }
        public double calculateface(){
            return getDistance() * 20;
        }
    }
 class InvalidRideTypeException extends Exception{
    public InvalidRideTypeException(String message){
        super(message);
    }
 }
 public class project{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.print("enter the ride type(bike/car):");
            String rideType=sc.nextLine();
            // input distance//
            System.out.print("enter the distance in km:");
            double distance=sc.nextDouble();
            sc.nextLine();
            String driverName=sc.nextLine();
            System.out.println("enter the drivername:");
            String vehicleNumber=sc.nextLine();
            System.out.println("enter the vehicle number:");
            Ride ride;
            if(rideType.equals("bike")){
                ride=new BikeRide(driverName, vehicleNumber, distance);
            }else if(rideType.equals("Car")){
                ride=new CarRide(driverName, vehicleNumber, distance);
            }else{
                throw new
                InvalidRideTypeException("InvalidRideTypeEnter");
            }
            System.out.println("\n Drivername:"+ride.getDriverName());
            System.out.println(" vehicleNumber:"+ride.getVehicleNumber());
            System.out.println(" distance:"+ride.getDistance());
            System.out.println(" Fare:"+ride.calculateface());
    }
    catch(InvalidRideTypeException e){
        System.out.println("Error"+e.getMessage());
    } catch(Exception e){
        System.out.println("Error:Invalid input!");
    } finally{
        sc.close();
    }
 }
}