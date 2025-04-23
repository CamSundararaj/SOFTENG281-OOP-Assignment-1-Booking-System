package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ActivityType;

public class Activity {
  // Activities have 3 integral fields
  private String name;
  private ActivityType type;
  private String id;

  public Activity(String name, ActivityType type, String id) {
    // Constructor Method
    this.name = name;
    this.type = type;
    this.id = id;
  }

  // Returns name of given activity
  public String getName() {
    return this.name;
  }

  // Returns ActivityType enum of given activity
  public ActivityType getType() {
    return this.type;
  }

  // Returns the ID associated with the activity
  public String getId() {
    return this.id;
  }
}
