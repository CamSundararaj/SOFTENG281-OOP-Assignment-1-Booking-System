package nz.ac.auckland.se281;
import java.util.ArrayList;

import nz.ac.auckland.se281.Types.ReviewType;

public class ExpertReview extends Review {
  private boolean wouldRecommend;
  private String image = null;

  public ExpertReview(String reviewerName, String reviewText, String id, int ratingUnrounded, String wouldRecommendBoolText) {
    //Calls super constructor for main review info
    super(ReviewType.EXPERT, reviewerName, reviewText, id, ratingUnrounded);
    
    //Turn yes or no answer into boolean for recommendation
    if (wouldRecommendBoolText.equals("y")) {
      wouldRecommend = true;
    } else {
      wouldRecommend = false;
    }
  }

  //Sets the expert review image to the given image
  public void setImage(String imgName) {
    image = imgName;
  }

  @Override
  public void displayReview() {
    //Display base info first
    super.displayReview();

    //Display if recommended
    if (wouldRecommend) {
      MessageCli.REVIEW_ENTRY_RECOMMENDED.printMessage();
    }

    //Display all images related to a given expert review
    if (image != null) {
      MessageCli.REVIEW_ENTRY_IMAGES.printMessage(image);
    }
  }
}
