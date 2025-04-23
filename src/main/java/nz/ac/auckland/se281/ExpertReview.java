package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.ReviewType;

public class ExpertReview extends Review {
  private boolean wouldRecommend;
  private ArrayList<String> allImages = new ArrayList<String>(); // Create image list to print later

  public ExpertReview(
      String reviewerName,
      String reviewText,
      String id,
      int ratingUnrounded,
      String wouldRecommendBoolText) {
    // Calls super constructor for main review info
    super(ReviewType.EXPERT, reviewerName, reviewText, id, ratingUnrounded);

    // Turn yes or no answer into boolean for recommendation
    if (wouldRecommendBoolText.equals("y")) {
      wouldRecommend = true;
    } else {
      wouldRecommend = false;
    }
  }

  // Adds the expert review image to the array list of images
  public void addImage(String imgName) {
    allImages.add(imgName);
  }

  @Override
  public void displayReview() {
    // Display base info first
    super.displayReview();

    // Display if recommended
    if (wouldRecommend) {
      MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
    }

    // Display all images related to a given expert review
    if (allImages.size() != 0) {
      String jointFullImageString = ""; // List of all images in one string

      // Concatenates all images together
      for (String image : allImages) {
        jointFullImageString += image;

        // Add commas to list if not last image
        if (image != allImages.getLast()) {
          jointFullImageString += ",";
        }
      }

      // Lists all uploaded images
      MessageCli.REVIEW_ENTRY_IMAGES.printMessage(jointFullImageString);
    }
  }
}
