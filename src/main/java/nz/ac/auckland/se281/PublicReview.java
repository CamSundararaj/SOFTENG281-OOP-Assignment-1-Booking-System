package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class PublicReview extends Review {
  private boolean anonymous; // Whether to keep name hidden
  private boolean endorsed = false; // Whether admin have endorsed the review

  public PublicReview(
      String reviewerName,
      String reviewText,
      String id,
      String anonymousBoolText,
      int ratingUnrounded) {
    // calls super constructor for main review info
    super(ReviewType.PUBLIC, reviewerName, reviewText, id, ratingUnrounded);

    // Turn yes or no answer into boolean for anonymity
    if (anonymousBoolText.equals("y")) {
      anonymous = true;
    } else {
      anonymous = false;
    }

    // Reviews set to be anonymous have hidden names
    if (anonymous) {
      this.reviewerName = "Anonymous";
    }
  }

  // If endorsed by admin switch boolean (Cannot unendorse)
  public void setEndorsed() {
    endorsed = true;
  }

  @Override
  public void displayReview() {
    // Display base information
    super.displayReview();

    // Display if a public review has been endorsed by admin
    if (endorsed) {
      MessageCli.REVIEW_ENTRY_ENDORSED.printMessage();
    }
  }
}
