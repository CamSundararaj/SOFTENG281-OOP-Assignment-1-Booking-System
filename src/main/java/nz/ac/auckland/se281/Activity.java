package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
  //Activities have 3 integral fields
  private String name;
  private ActivityType type;
  private String id;

  public Activity(String name, ActivityType type, String id) {
    //Constructor Method
    this.name = name;
    this.type = type;
    this.id = id;
  }
  
}
