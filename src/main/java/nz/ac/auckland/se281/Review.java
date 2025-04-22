package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class Review {
  //3 Fields shared among any type of review
  protected ReviewType type;
  protected String reviewerName;
  protected String reviewText;
  protected String id;

  public Review(ReviewType type, String reviewerName, String reviewText, String id) {
    //Constructor method for 3 instance fields
    this.type = type;
    this.reviewerName = reviewerName;
    this.reviewText = reviewText;
    this.id = id;
  }
  
  //Returns a review instance's id
  public String getId() {
    return this.id;
  }

  //Prints succesful creation message
  public void printAddReview(String acName) {
    MessageCli.REVIEW_ADDED.printMessage(this.type.toString(), this.id, acName);
  }
}
