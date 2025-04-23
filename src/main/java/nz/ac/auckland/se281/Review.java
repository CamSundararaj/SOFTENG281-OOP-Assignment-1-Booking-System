package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

abstract class Review {
  // 5 Fields shared among any type of review
  protected ReviewType type;
  protected String reviewerName;
  protected String reviewText;
  protected int rating;
  protected String id;

  public Review(
      ReviewType type, String reviewerName, String reviewText, String id, int ratingUnrounded) {
    // Constructor method for 5 instance fields
    this.type = type;
    this.reviewerName = reviewerName;
    this.reviewText = reviewText;
    this.id = id;

    // Adjust to nearest valid rating
    if (ratingUnrounded < 1) {
      rating = 1;
    } else if (ratingUnrounded > 5) {
      rating = 5;
    } else {
      rating = ratingUnrounded;
    }
  }

  // Returns a review instance's id
  public String getId() {
    return this.id;
  }

  // Returns a review instance's rating (1-5)
  public int getRating() {
    return this.rating;
  }

  // Prints succesful creation message
  public void printAddReview(String acName) {
    MessageCli.REVIEW_ADDED.printMessage(this.type.toString(), this.id, acName);
  }

  // Displays base review entry info when searched for
  public void displayReview() {
    MessageCli.REVIEW_ENTRY_HEADER.printMessage(
        "" + rating, "5", type.toString(), id, reviewerName);
    MessageCli.REVIEW_ENTRY_REVIEW_TEXT.printMessage(reviewText);
  }
}
