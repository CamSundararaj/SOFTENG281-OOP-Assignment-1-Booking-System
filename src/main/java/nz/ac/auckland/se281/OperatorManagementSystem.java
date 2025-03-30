package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  //List to track all created operators
  ArrayList<Operator> allOperators = new ArrayList<Operator>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    int numOperators = allOperators.size(); //Number of operators created successfully

      if (numOperators == 1) {
        //Prints singular operator found
        MessageCli.OPERATORS_FOUND.printMessage("is","1","",":");
      }
      else if (numOperators > 1) {
        //Prints there are multiple operators found
        MessageCli.OPERATORS_FOUND.printMessage("are",""+numOperators,"s",":");
      }
      else{
        //Prints there are no operators found
        MessageCli.OPERATORS_FOUND.printMessage("are","no","s",".");
      }

      //print all operators
      for (Operator tourOperator : allOperators) {
        MessageCli.OPERATOR_ENTRY.printMessage(tourOperator.getName(),tourOperator.getId(),tourOperator.getLocation().getFullName());
      }
  }

  //Create Operator Function: Takes an inputted string and returns a string of the uppercased initials of each word
  public String splitInitials(String name) {
    String[] nameSplit = name.split(" "); //Splits words into an array
    String initials = "";//String to hold initials of each word

    //Gets capital initials of word and stores them
    for (String word : nameSplit) {
      initials += word.toUpperCase().charAt(0);
    }

    return initials;
  }

  public void createOperator(String operatorName, String location) {
    // TODO implement
    //Get the location enum from the inputted name
    Location locationFound = Location.fromString(location);

    //splits operator into initials for ID
    String nameInitials = splitInitials(operatorName);

    //Creates full operator id with set id-number (does not increment)
    String fullOperatorId = nameInitials + "-" + locationFound.getLocationAbbreviation() + "-" + "001";

    allOperators.add(new Operator(operatorName,locationFound,fullOperatorId));

    //Print the created operator's name, operatorID, and location
    MessageCli.OPERATOR_CREATED.printMessage(operatorName,fullOperatorId,locationFound.getFullName());

  }

  public void viewActivities(String operatorId) {
    // TODO implement
  }

  public void createActivity(String activityName, String activityType, String operatorId) {
    // TODO implement
  }

  public void searchActivities(String keyword) {
    // TODO implement
  }

  public void addPublicReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addPrivateReview(String activityId, String[] options) {
    // TODO implement
  }

  public void addExpertReview(String activityId, String[] options) {
    // TODO implement
  }

  public void displayReviews(String activityId) {
    // TODO implement
  }

  public void endorseReview(String reviewId) {
    // TODO implement
  }

  public void resolveReview(String reviewId, String response) {
    // TODO implement
  }

  public void uploadReviewImage(String reviewId, String imageName) {
    // TODO implement
  }

  public void displayTopActivities() {
    // TODO implement
  }
}
