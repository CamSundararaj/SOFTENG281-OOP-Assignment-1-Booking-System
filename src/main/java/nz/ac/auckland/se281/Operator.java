package nz.ac.auckland.se281;

// import java.util.ArrayList;

import nz.ac.auckland.se281.Types.Location;

public class Operator {

  //List to track all created operators
  // ArrayList<Operator> allOperators = new ArrayList<Operator>();

  //Operator main instance fields
  private String operatorName;
  private Location operatorLocation;
  private String operatorId;

  public Operator(String name, Location location, String id) {
    //Constructor Method
    this.operatorName = name;
    this.operatorLocation = location;
    this.operatorId = id;
  }

  //Returns name of given operator
  public String getName(){
    return this.operatorName;
  }

  //Returns location enum of given operator
  public Location getLocation(){
    return this.operatorLocation;
  }

  //Returns the full ID associated with the operator
  public String getId(){
    return this.operatorId;
  }
}
