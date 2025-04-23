package nz.ac.auckland.se281;

import nz.ac.auckland.se281.Types.ReviewType;

public class PrivateReview extends Review {
  private String email;
  private boolean followUp;
  private String resolveMessage = null;

  // ReviewType.PRIVATE, reviewerName, reviewText, reviewId, ratingUnrounded
  public PrivateReview(
      String reviewerName,
      String reviewText,
      String id,
      int ratingUnrounded,
      String email,
      String followUpBoolText) {
    // Calls super constructor for main review info
    super(ReviewType.PRIVATE, reviewerName, reviewText, id, ratingUnrounded);

    this.email = email; // Private-review specific instance field

    // Turn yes or no answer into boolean for needing to follow up
    if (followUpBoolText.equals("y")) {
      followUp = true;
    } else {
      followUp = false;
    }
  }

  // Set resolve response for a follow-up'd private review
  public void setResolveMessage(String msg) {
    resolveMessage = msg;
  }

  @Override
  public void displayReview() {
    // Display base info first
    super.displayReview();

    // Display the status of following up on the private review
    if (followUp) {
      // If followUp is requested and there is no resolve message-
      // -then a follow up is needed otherwise print resolve response
      if (resolveMessage == null) {
        MessageCli.REVIEW_ENTRY_FOLLOW_UP.printMessage(email);
      } else {
        MessageCli.REVIEW_ENTRY_RESOLVED.printMessage(resolveMessage);
      }
    } else {
      // No follow up request means empty resolve message
      MessageCli.REVIEW_ENTRY_RESOLVED.printMessage("-");
    }
  }
}
