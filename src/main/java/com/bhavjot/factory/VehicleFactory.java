package com.bhavjot.factory;

import com.bhavjot.models.Bike;
import com.bhavjot.models.Car;
import com.bhavjot.models.Vehicle;

import java.util.Objects;

public class VehicleFactory {
    public Vehicle getVehicle(String vehicleNumber, String vehicleType) {
        if(Objects.equals(vehicleType, "Car")){
            return new Car(vehicleType,vehicleNumber);
        }
        return new Bike(vehicleType,vehicleNumber);
    }
}
