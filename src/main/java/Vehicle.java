/**
 * tracks state ffor a vehicle: mileage and current fuel.
 * @author jonatan bar on
 * @version 1.0
 * @since September 2025
 */

public class Vehicle {
    //the vehicle make
    public String make;
    //vehicle
    public String model;
    //year
    public int year;
    //mileage
    public double mileage = 0.0;
    //how much fuel the car has
    public double currentFuel;
    //fuel capacity
    public double fuelCapacity;
    //fuel efficiency
    public double fuelEfficiency;
    /** 
     * @param make the make of the car
     * @param model the model of the vehicle
     * @param year the year
     * @param mileage mileage
     * @param currentFuel how much fuel the car has
     * @param fuelCapacity fuel capacity
     * @param fuelEfficiency fuel efficiency
     */
    public Vehicle (String make, String model, int year, double mileage, double currentFuel,
                         double fuelCapacity, double fuelEfficiency){
        this.make = make;
        this.model = model;
        this.year = year;
        this.mileage = mileage;
        this.currentFuel = currentFuel;
        this.fuelCapacity  = fuelCapacity;
        this.fuelEfficiency = fuelEfficiency;
    }


}
