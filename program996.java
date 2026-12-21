/*
  ParkingLot Automation System

  Step1 : Create rerured enums
  Step2: Vehicle Hierarchy Creation
  Step3: vehicleFactory Creation (factory Patteren)
  Step4: ParkingSpot Hirrarchy
  Step5: ParkingObserver Class
  Step6: ParkingFloor Class
  Step7: ParkingDisplayBoard (observer Pattern)
  Step8: ParkingStrategy Class(StrategyPattern)
  step9: PricingStrategy Class (strategy Pattern)
  Step10: PaymentStrategy Class
  Step11: PekingTicket Class
  Step12: Entry Class
  Step13: ExitGate Class
  step14: ParkingLot Class (Singleton Pattern)
  Step15: Main Class (Controller)

*/

import java.util.*;
import java.time.Duration;
import java.time.LocalDateTime;

//////////////////////////////////////////////////
//Step !: Create Eums
//It Is used to create fixed constansts which are required
//Throught the project
/////////////////////////////////////////////////////

enum VechileType
{
    Bike,
    Car,
    Truck,
}
// REpresent sifferent types of parking spots
enum SpotType
{
    Bike,
    Car,
    Truck,
}
//Represents the currrent state of parking ticket
enum TicketStatus
{
    ACTIVE,
    CLOSED,
}

class program996
{
    public static void main(String A[])
    {

    }
}