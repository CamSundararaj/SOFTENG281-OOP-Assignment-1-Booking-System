package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class Review {
  //3 Fields shared among any type of review
  protected ReviewType type;
  protected String reviewerName;
  protected String reviewText;

  public Review(ReviewType type, String reviewerName, String reviewText) {
    //Constructor method for 3 instance fields
    this.type = type;
    this.reviewerName = reviewerName;
    this.reviewText = reviewText;
  }
}
