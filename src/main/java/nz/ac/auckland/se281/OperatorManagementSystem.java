package nz.ac.auckland.se281;

import java.util.ArrayList;
import nz.ac.auckland.se281.Types.ActivityType;
import nz.ac.auckland.se281.Types.Location;

public class OperatorManagementSystem {

  // Array list to track all created operators
  private ArrayList<Operator> allOperators = new ArrayList<Operator>();

  // Array list to track all activities
  private ArrayList<Activity> allActivities = new ArrayList<Activity>();

  // Array list to track all Reviews
  private ArrayList<Review> allReviews = new ArrayList<Review>();

  // Do not change the parameters of the constructor
  public OperatorManagementSystem() {}

  // Search-Operators Method: checks if a given operator should be included in the query
  private boolean isBeingSearchedFor(String keywordInput, Operator operatorChecking) {
    // Get name and location of the given operator to check against
    String opName = operatorChecking.getName().toLowerCase();
    Location location = operatorChecking.getLocation();

    // Assume operator is not in the query
    boolean searchedFor = false;

    // The operator is part of the query if the operator-name or location-name/abbreviation-
    // -contains the given input (All set to lowercase so condition is case-insensitive)
    // Or if the given input is the * special character to print all operators
    if (keywordInput.contains("*")
        || opName.contains(keywordInput)
        || location.getFullName().toLowerCase().contains(keywordInput)
        || location.getLocationAbbreviation().toLowerCase().contains(keywordInput)) {
      searchedFor = true;
    }

    return searchedFor;
  }

  // Provided a search query word to see if the current operators name-
  // -or location contains the given substring, and outputs all relevant operators
  public void searchOperators(String keyword) {
    // Input word formatted to lowercase for comparison and extraneous spaces removed
    String wordToCheckFor = keyword.trim().toLowerCase();

    int numOperatorsReturned = 0; // Number of operators returned for a given query

    // Counts how many operators will be returned in a query
    for (Operator tourOperator : allOperators) {
      if (isBeingSearchedFor(wordToCheckFor, tourOperator)) {
        numOperatorsReturned++;
      }
    }

    // Prints relevant number of operators to return for a given search query
    if (numOperatorsReturned == 1) {
      // Prints singular operator found
      MessageCli.OPERATORS_FOUND.printMessage("is", "1", "", ":");
    } else if (numOperatorsReturned > 1) {
      // Prints there are multiple operators found
      MessageCli.OPERATORS_FOUND.printMessage("are", "" + numOperatorsReturned, "s", ":");
    } else {
      // Prints there are no operators found
      MessageCli.OPERATORS_FOUND.printMessage("are", "no", "s", ".");
    }

    // print all operators for a query
    for (Operator tourOperator : allOperators) {
      if (isBeingSearchedFor(wordToCheckFor, tourOperator)) {
        MessageCli.OPERATOR_ENTRY.printMessage(
            tourOperator.getName(), tourOperator.getId(), tourOperator.getLocation().getFullName());
      }
    }
  }

  // Create Operator Method: Checks if inputted operator has a valid name and valid locatoion
  private boolean hasValidNameAndLocation(String operatorName, String location) {
    boolean isValidNameAndLocation = true; // Assumes input was valid

    // Ensures inputted name has at least 3 characters, and inputted-
    // -location actually exists, otherwise error is thrown
    if (operatorName.trim().length() < 3) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_OPERATOR_NAME.printMessage(operatorName);
      isValidNameAndLocation = false;
    } else if (Location.fromString(location) == null) {
      MessageCli.OPERATOR_NOT_CREATED_INVALID_LOCATION.printMessage(location);
      isValidNameAndLocation = false;
    }

    return isValidNameAndLocation;
  }

  // Create Operator Method: Takes an inputted string and-
  // -returns a string of the uppercased initials of each word
  private String splitInitials(String name) {
    String[] nameSplit = name.split(" "); // Splits words into an array
    String initials = ""; // String to hold initials of each word

    // Gets capital initials of word and stores them
    for (String word : nameSplit) {
      initials += word.toUpperCase().charAt(0);
    }

    return initials;
  }

  // Create Operator Method: Ensures the operator to be created has a unique name and location
  private boolean isValidNewOperator(String opName, Location locationFound) {
    boolean validOp = true; // Assume operator is unique

    // Check name and location is unique by checking against all created operators
    for (Operator operator : allOperators) {
      if ((opName.equals(operator.getName()))
          && (locationFound.getFullName().equals(operator.getLocation().getFullName()))) {
        validOp = false; // If name and location is not distinct set unique boolean to false
      }
    }

    return validOp; // Return uniqueness variable
  }

  // Create Operator Method: Finds unqiue id depending on location
  private String createUniqueId(Location location) {
    int locationCount = 1; // Id number count
    String uniqueId = ""; // Id to return

    for (Operator operator : allOperators) {
      if (operator.getLocation().getFullName().equals(location.getFullName())) {
        // Increments id number for every instance of an operator in the location found
        locationCount++;
      }
    }

    // Adds preceding zeroes to keep id number to 3 digits
    if (locationCount < 10) {
      uniqueId = "00";
    } else if (locationCount < 100) {
      uniqueId = "0";
    }

    // Adds id number to string to return
    uniqueId += locationCount;

    return uniqueId;
  }

  // Validates and creates a tour operator for a given location, providing each with a unique Id
  public void createOperator(String operatorName, String location) {

    // Ensures inputted name and location meet requirements,
    // otherwise sends error and ends create operator method
    if (!hasValidNameAndLocation(operatorName, location)) {
      return; // Ends method if invalid input
    }

    // Get the location enum from the inputted name
    Location locationFound = Location.fromString(location);

    // splits operator into initials for ID
    String nameInitials = splitInitials(operatorName);

    // Creates unique id number depending on the location of operator
    String idNum = createUniqueId(locationFound);

    // Creates full unique operator id
    String fullOperatorId =
        nameInitials + "-" + locationFound.getLocationAbbreviation() + "-" + idNum;

    // Checks that the operator has a unique name in a unique location
    if (isValidNewOperator(operatorName, locationFound)) {
      // Add verified new operator to the list of all created operators
      allOperators.add(new Operator(operatorName, locationFound, fullOperatorId));

      // Print the created operator's name, operatorID, and location
      MessageCli.OPERATOR_CREATED.printMessage(
          operatorName, fullOperatorId, locationFound.getFullName());
    } else {
      // If the name and location is not unique, do not create and save the operator
      MessageCli.OPERATOR_NOT_CREATED_ALREADY_EXISTS_SAME_LOCATION.printMessage(
          operatorName, locationFound.getFullName());
    }
  }

  // Checks if the inputted id to view activities under is an actual operator's id
  private boolean hasValidOperatorId(String opId) {
    // Check through all operators for the inputted id
    for (Operator op : allOperators) {
      if (op.getId().equals(opId)) {
        // If id is found return true
        return true;
      }
    }

    // If no matching id is found, return false
    return false;
  }

  // Finds an operator given their id
  private Operator findOperatorById(String givenOpId) {
    // Loop through every operator to see which one the id refers to
    for (Operator operator : allOperators) {
      if (operator.getId().equals(givenOpId)) {
        return operator; // If id is equal return that operator
      }
    }

    // Id already checked to be valid, but default return value null
    return null;
  }

  // View all activities provided from a specific operator via the operator id
  public void viewActivities(String operatorId) {
    // Checks if inputted id is valid
    if (!hasValidOperatorId(operatorId)) {
      // Throws error if id is invalid (doesn't exist)
      MessageCli.OPERATOR_NOT_FOUND.printMessage(operatorId);
      return;
    }

    int numActivities = 0; // Stores how many activities a given operator has

    // Finds the operator who's activities are being found
    Operator givenOpforActivities = findOperatorById(operatorId);

    // Finds how many activities the given operator has
    for (Activity ac : allActivities) {
      if (ac.getId().contains(operatorId)) {
        numActivities++;
      }
    }

    // Prints found message depending on how many activities there are to print
    if (numActivities == 1) {
      // Prints there is a singular activity found
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
    } else if (numActivities >= 2) {
      // Prints there are multiple activities found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "" + numActivities, "ies", ":");
    } else {
      // Prints there are no activities found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    }

    // Prints all relevant activities in correct format
    for (Activity ac : allActivities) {
      // If the activity id has the operator id then it should be printed (belongs to that operator)
      if (ac.getId().contains(operatorId)) {
        MessageCli.ACTIVITY_ENTRY.printMessage(
            ac.getName(), ac.getId(), ac.getType().toString(), givenOpforActivities.getName());
      }
    }
  }

  // Checks if inputted activity name meets length requirement
  private boolean hasValidActivityName(String acName) {
    if (acName.trim().length() < 3) {
      // If length requirement is not met (surrounding spaces not included) return false
      return false;
    } else {
      // If name is long enough return true
      return true;
    }
  }

  // Create a unique id number for each activity for a given operator
  private String createActivityIdNum(String operatorId) {
    int activityCount = 1; // Id number count
    String uniqueId = ""; // Id to return

    for (Activity activity : allActivities) {
      if (activity.getId().contains(operatorId)) {
        // Increments id number for every instance of an activity in the operator found
        activityCount++;
      }
    }

    // Adds preceding zeroes to keep id number to 3 digits
    if (activityCount < 10) {
      uniqueId = "00";
    } else if (activityCount < 100) {
      uniqueId = "0";
    }

    // Adds id number to string to return
    uniqueId += activityCount;

    return uniqueId; // Return activity unique id
  }

  // Creates an activity that an operator can provide given an activity name, type, and an operator
  // creating it (by id)
  public void createActivity(String activityName, String activityType, String operatorId) {
    // Checks if inputted id is valid
    if (!hasValidOperatorId(operatorId)) {
      // Throw error if id is invalid (doesn't exist)
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_OPERATOR_ID.printMessage(operatorId);
      return;
    }

    // Checks if inputted name is valid
    if (!hasValidActivityName(activityName)) {
      // Throw error if name is invalid (too short)
      MessageCli.ACTIVITY_NOT_CREATED_INVALID_ACTIVITY_NAME.printMessage(activityName);
      return;
    }

    activityName = activityName.trim(); // Remove extraneous spaces from activity name

    String activityId = ""; // Every activity has a unique id

    // Get Activity type enum from given string type
    ActivityType acType = ActivityType.fromString(activityType);

    // Finds which operator is making a new activity
    Operator givenOpThatsCreatingActtivity = findOperatorById(operatorId);

    // Creates activity with incrementing id number based on how many activities an operator has
    activityId = operatorId + "-" + createActivityIdNum(operatorId);

    // Adds new activity to full list
    allActivities.add(new Activity(activityName, acType, activityId));

    // Prints succesful activity creation
    MessageCli.ACTIVITY_CREATED.printMessage(
        activityName, activityId, acType.toString(), givenOpThatsCreatingActtivity.getName());
  }

  // Whether or not the given activity meets the search criteria via keyword
  private boolean isAnActivityBeingSearchedFor(
      String keyword, String acName, ActivityType acType, Operator acOperator) {
    Location location = acOperator.getLocation();

    // Keep all strings lowercase so they are comparable, and remove extra spaces
    keyword = keyword.trim().toLowerCase();

    if (keyword.equals("*")) {
      // * returns all activities so the given activiy is always being searched for
      return true;
    } else if (acName.toLowerCase().contains(keyword)) {
      // Checks if the activity name contains the keyword
      return true;
    } else if (acType.toString().toLowerCase().contains(keyword)) {
      // Checks if the activity type contains the keyword
      return true;
    } else if (location.getNameEnglish().toLowerCase().contains(keyword)
        || location.getNameTeReo().toLowerCase().contains(keyword)
        || location.getLocationAbbreviation().toLowerCase().contains(keyword)) {
      // Checks if the location in english, maori, or abbreviation contains the keyword
      return true;
    }

    // If not being searched for, don't return to user
    return false;
  }

  // Returns the operator for a given activity
  private Operator findOperatorByAcId(String acId) {
    // Searched every operator. Activity belongs to operator-
    // -if the activity id has the operator id within it.
    for (Operator operator : allOperators) {
      if (acId.contains(operator.getId())) {
        return operator;
      }
    }

    return null;
  }

  // The SEARCH_ACTIVITIES command searches for activities-
  // -by keyword in the activity name or type or operator location.
  public void searchActivities(String keyword) {
    int numActivitiesFound = 0; // Counts how many activities are to be returned in  a given query.

    // Counts how many activities fulfill the search condition
    for (Activity ac : allActivities) {
      // Finds operator for a given activity
      Operator givenOpforActivities = findOperatorByAcId(ac.getId());

      if (isAnActivityBeingSearchedFor(keyword, ac.getName(), ac.getType(), givenOpforActivities)) {
        numActivitiesFound++;
        // Increments how many activities meet the search criteria to adjust found message
      }
    }

    // Prints found message depending on how many activities there are to print
    if (numActivitiesFound == 1) {
      // Prints there is a singular activity found
      MessageCli.ACTIVITIES_FOUND.printMessage("is", "1", "y", ":");
    } else if (numActivitiesFound >= 2) {
      // Prints there are multiple activities found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "" + numActivitiesFound, "ies", ":");
    } else {
      // Prints there are no activities found
      MessageCli.ACTIVITIES_FOUND.printMessage("are", "no", "ies", ".");
    }

    // Searches through every activity and prints every-
    // -activity that meets the search query in activity name, type
    for (Activity ac : allActivities) {
      // Finds operator for a given activity
      Operator givenOpforActivities = findOperatorByAcId(ac.getId());

      if (isAnActivityBeingSearchedFor(keyword, ac.getName(), ac.getType(), givenOpforActivities)) {
        // Prints out given activity as it met search query
        MessageCli.ACTIVITY_ENTRY.printMessage(
            ac.getName(), ac.getId(), ac.getType().toString(), givenOpforActivities.getName());
      }
    }
  }

  // Returns the activity represented by the given unique id
  private Activity findActivitybyActivityId(String acId) {
    // Loop through every activity until activity id matches, then return that activity
    for (Activity ac : allActivities) {
      if (ac.getId().equals(acId)) {
        return ac;
      }
    }

    // If no activity matches, null is returned
    return null;
  }

  // Returns whether an activity exists for a given activity id
  private boolean hasValidAcId(String acId) {
    for (Activity ac : allActivities) {
      if (ac.getId().equals(acId)) {
        // If an activity is found with the same unique qualifier then it must exist
        return true;
      }
    }

    // If no matching Id is found, it is an invalid id
    return false;
  }

  // Counts which review # for a given activity it is
  private int revCount(Activity ac) {
    int numReviewsforAc = 1; // Assumes the review is the first review

    // Loop through every review, if a review is found for an activity increment number of reviews
    for (Review re : allReviews) {
      if (re.getId().contains(ac.getId())) {
        numReviewsforAc++;
      }
    }

    return numReviewsforAc;
  }

  // Add review visible to everyone on activity via its id. Passed in array: name, anonymousness,
  // rating, review text
  public void addPublicReview(String activityId, String[] options) {
    // Checks for valid activity id to add review, if not throws error
    if (!hasValidAcId(activityId)) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    // Finds the activity for which the review is being added-
    // -so that activity fields can be utilised
    Activity givenAcToReview = findActivitybyActivityId(activityId);

    // Creates Id for Review specifically, should increment
    String reviewId = givenAcToReview.getId() + "-R" + revCount(givenAcToReview);

    // Splits inputted array into relevant fields
    String reviewerName = options[0];
    String anonymousBoolText = options[1];
    int ratingUnrounded = Integer.parseInt(options[2]);
    String reviewText = options[3];

    // Create new public review
    Review givenPublicReview =
        new PublicReview(reviewerName, reviewText, reviewId, anonymousBoolText, ratingUnrounded);

    // Adds new review to master list
    allReviews.add(givenPublicReview);

    // Prints succesful public review made
    givenPublicReview.printAddReview(givenAcToReview.getName());
  }

  // Add review only visible to operator via its id. Passed in array: name, email, rating, review
  // text, follow up request
  public void addPrivateReview(String activityId, String[] options) {
    // Checks for valid activity id to add review, if not throws error
    if (!hasValidAcId(activityId)) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    // Finds the activity for which the review is being added-
    // -so that activity fields can be utilised
    Activity givenAcToReview = findActivitybyActivityId(activityId);

    // Creates Id for Review specifically, should increment
    String reviewId = givenAcToReview.getId() + "-R" + revCount(givenAcToReview);

    // Splits inputted array into relevant fields
    String reviewerName = options[0];
    String email = options[1];
    int ratingUnrounded = Integer.parseInt(options[2]);
    String reviewText = options[3];
    String followUpBoolText = options[4];

    // Create new private review
    Review givenPrivateReview =
        new PrivateReview(
            reviewerName, reviewText, reviewId, ratingUnrounded, email, followUpBoolText);

    // Adds new review to master list
    allReviews.add(givenPrivateReview);

    // Prints succesful private review made
    givenPrivateReview.printAddReview(givenAcToReview.getName());
  }

  // Add review visible to everyone made by expert in field. Passed in array: name, rating, review
  // text, recommendation status
  public void addExpertReview(String activityId, String[] options) {
    // Checks for valid activity id to add review, if not throws error
    if (!hasValidAcId(activityId)) {
      MessageCli.REVIEW_NOT_ADDED_INVALID_ACTIVITY_ID.printMessage(activityId);
      return;
    }

    // Finds the activity for which the review is being added-
    // -so that activity fields can be utilised
    Activity givenAcToReview = findActivitybyActivityId(activityId);

    // Creates Id for Review specifically, should increment
    String reviewId = givenAcToReview.getId() + "-R" + revCount(givenAcToReview);

    // Splits inputted array into relevant fields
    String reviewerName = options[0];
    int ratingUnrounded = Integer.parseInt(options[1]);
    String reviewText = options[2];
    String wouldReccomendBoolText = options[3];

    // Create new expert review
    Review givenExpertReview =
        new ExpertReview(
            reviewerName, reviewText, reviewId, ratingUnrounded, wouldReccomendBoolText);

    // Adds new review to master list
    allReviews.add(givenExpertReview);

    // Prints succesful expert review made
    givenExpertReview.printAddReview(givenAcToReview.getName());
  }

  // Prints all reviews for a given activity via its id
  public void displayReviews(String activityId) {
    // Throws error if inputted id is invalid
    if (!hasValidAcId(activityId)) {
      MessageCli.ACTIVITY_NOT_FOUND.printMessage(activityId);
      return;
    }

    // Keeps track of how many reviews meet the activity id search query to adjust the 'found'
    // message
    int numReviewsToDisplay = 0;

    // Increment for every review of an activity found
    for (Review rev : allReviews) {
      if (rev.getId().contains(activityId)) {
        numReviewsToDisplay++;
      }
    }

    // Find the activity for which reviews will be displayed
    Activity givenAc = findActivitybyActivityId(activityId);

    // Provides quantity-specific found message
    if (numReviewsToDisplay == 1) {
      // For singular review found
      MessageCli.REVIEWS_FOUND.printMessage("is", "1", "", givenAc.getName());
    } else if (numReviewsToDisplay >= 2) {
      // For multiple reviews found
      MessageCli.REVIEWS_FOUND.printMessage(
          "are", "" + numReviewsToDisplay, "s", givenAc.getName());
    } else {
      // For no reviews found
      MessageCli.REVIEWS_FOUND.printMessage("are", "no", "s", givenAc.getName());
    }

    // Display every review found for the given activity
    for (Review rev : allReviews) {
      if (rev.getId().contains(activityId)) {
        rev.displayReview();
      }
    }
  }

  // Finds whether the reviewId actually belongs to a given review
  private boolean isValidReviewId(String revId) {
    // Loop through every review until a match is found
    for (Review review : allReviews) {
      if (review.getId().equals(revId)) {
        return true; // If match is found it is a valid id
      }
    }

    return false;
  }

  // Fins a given review from its id
  private Review findReviewFromRevId(String revId) {
    // Loops through every review until a match is found
    for (Review review : allReviews) {
      if (review.getId().equals(revId)) {
        return review; // If match is found return
      }
    }

    return null;
  }

  // Administrators can add an endorsement on public reviews
  public void endorseReview(String reviewId) {
    // If id is invalid throw error
    if (!isValidReviewId(reviewId)) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    // As id is confirmed valid we can find which review it refers to
    Review givenReview = findReviewFromRevId(reviewId);

    // If the review is not a public review it cannot be endorsed
    if (!(givenReview instanceof PublicReview)) {
      MessageCli.REVIEW_NOT_ENDORSED.printMessage(reviewId);
    } else {
      // Must be public review, so can cast to subclass from review
      PublicReview givenPublicReview = (PublicReview) givenReview;

      givenPublicReview.setEndorsed(); // Endorse the review
      MessageCli.REVIEW_ENDORSED.printMessage(reviewId);
    }
  }

  // Operators can follow up on private reviews that requested so
  public void resolveReview(String reviewId, String response) {
    // If id is invalid throw error
    if (!isValidReviewId(reviewId)) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    // As id is confirmed valid we can find which review it refers to
    Review givenReview = findReviewFromRevId(reviewId);

    // If the review is not a private review it cannot be resolved
    if (!(givenReview instanceof PrivateReview)) {
      MessageCli.REVIEW_NOT_RESOLVED.printMessage(reviewId);
    } else {
      // Must be private review, so can cast to subclass from review
      PrivateReview givenPrivateReview = (PrivateReview) givenReview;

      givenPrivateReview.setResolveMessage(response); // Resolve the review
      MessageCli.REVIEW_RESOLVED.printMessage(reviewId); // Succesful resolve
    }
  }

  // Experts can upload an image for the expert reviews
  public void uploadReviewImage(String reviewId, String imageName) {
    // If id is invalid throw error
    if (!isValidReviewId(reviewId)) {
      MessageCli.REVIEW_NOT_FOUND.printMessage(reviewId);
      return;
    }

    // As id is confirmed valid we can find which review it refers to
    Review givenReview = findReviewFromRevId(reviewId);

    if (!(givenReview instanceof ExpertReview)) {
      MessageCli.REVIEW_IMAGE_NOT_ADDED_NOT_EXPERT.printMessage(reviewId);
    } else {
      // Must be Expert review, so can cast to subclass from review
      ExpertReview givenExpertReview = (ExpertReview) givenReview;

      givenExpertReview.addImage(imageName); // Upload the image to the list
      MessageCli.REVIEW_IMAGE_ADDED.printMessage(imageName, reviewId); // Succesful upload
    }
  }

  // Returns whether the given activity occurs at the given location
  private boolean activityIsInLocation(Activity act, Location loc) {
    Operator givenOp = findOperatorByAcId(act.getId()); // Find operator of activity

    // Compare activity operator location to given location via english name
    if (givenOp.getLocation().getNameEnglish().equals(loc.getNameEnglish())) {
      return true;
    } else {
      return false;
    }
  }

  // Returns whether the given review is of the given activity
  private boolean reviewIsOfActivityInLocation(Review rev, Activity activity) {
    // If the review id contains the activity id the review must be of that activity
    if (rev.getId().contains(activity.getId())) {
      return true;
    } else {
      return false;
    }
  }

  // Displays the top activity in each location based on teh average rating of public and expert
  // reviews (Private ones are excluded)
  public void displayTopActivities() {
    // Values to calculate average
    int sum = 0;
    int numVal = 0;

    // Find average of a given activity
    int currentAvg = 0;

    // Holds top avg rating and top activity
    int topAvg = 0;
    Activity topActivity = null;

    // For each location
    for (Location location : Location.values()) {
      // For each activity
      for (Activity activity : allActivities) {
        // Reset averaging values
        sum = 0;
        numVal = 0;

        // *For each activity in the given location
        if (activityIsInLocation(activity, location)) {
          // For each review
          for (Review review : allReviews) {
            // *For each review of a given activity in the given location (not private ones)
            if (reviewIsOfActivityInLocation(review, activity)
                && (!(review instanceof PrivateReview))) {
              // Get averaging values summing from each review
              sum += review.getRating();
              numVal++;
            }
          }

          // Take average of ratings (avoid division by 0)
          if (numVal != 0) {
            currentAvg = sum / numVal;
          }

          // If average of ratings from this given activity is higher, it is a more popular activity
          // and replaces the current values for 'top activity'
          if (currentAvg > topAvg) {
            topAvg = currentAvg;
            topActivity = activity;
          }
        }
      }

      // No average means no reviews were found, so default nothing found message prints
      if (topAvg == 0) {
        MessageCli.NO_REVIEWED_ACTIVITIES.printMessage(location.getFullName());
      } else {
        // Otherwise print top activity information
        MessageCli.TOP_ACTIVITY.printMessage(
            location.getFullName(), topActivity.getName(), "" + topAvg);
      }
    }
  }
}
