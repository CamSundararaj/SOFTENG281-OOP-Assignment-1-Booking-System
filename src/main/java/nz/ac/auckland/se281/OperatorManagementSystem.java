package nz.ac.auckland.se281;

import java.util.ArrayList;

import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  //List to track all created operators
  ArrayList<Operator> allOperators = new ArrayList<Operator>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  public void searchOperators(String keyword) {
    // TODO implement

    if(keyword == "*"){
      //print all operators
    }
    else{
      //Prints there are no operators found
      MessageCli.OPERATORS_FOUND.printMessage("are","no","s",".");
    }
  }

  public void createOperator(String operatorName, String location) {
    // TODO implement
    //Get the location enum from the inputted name
    Location locationFound = Location.fromString(location);

    //Print the created operator's names
    MessageCli.OPERATOR_CREATED.printMessage(operatorName,"",locationFound.getFullName());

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
