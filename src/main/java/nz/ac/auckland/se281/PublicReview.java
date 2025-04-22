package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class PublicReview extends Review {
  private boolean anonymous;
  private int rating;

  public PublicReview(ReviewType type, String reviewerName, String reviewText, String id, String anonymousBoolText, int ratingUnrounded) {
    //calls super constructor for main review info
    super(type, reviewerName, reviewText, id, ratingUnrounded);

    //Turn yes or no answer into boolean for anonymity
    if (anonymousBoolText.equals("y")) {
      anonymous = true;
    } else {
      anonymous = false;
    }
  }
}
