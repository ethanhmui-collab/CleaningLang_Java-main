public class CleanedItems
{
  //  I. Constructor(s) and factory(s):
  //  PURPOSE:  To initialize '*this' to its default state.  No parameters.
  //	No return value.
  public
  CleanedItems			()
  {
  }

  //  II.  Accessors:
  //  PURPOSE:  To return 'true' if the floors have been cleaned, or 'false'
  //	otherwise.  No parameters
  public
  boolean	getHaveFloorsBeenCleaned()
  {
    return haveFloorsBeenCleaned_;
  }

  //  PURPOSE:  To return 'true' if the dishes have been cleaned, or 'false'
  //  otherwise.  No parameters
  public
  boolean	getHaveDishesBeenCleaned()
  {
    return haveDishesBeenCleaned_;
  }

  //  PURPOSE:  To return 'true' if the laundry has been cleaned, or 'false'
  //  otherwise.  No parameters
  public
  boolean	getHasLaundryBeenCleaned()
  {
    return hasLaundryBeenCleaned_;
  }

  //  PURPOSE:  To return 'true' if the bathrooms have been cleaned, or 'false'
  //  otherwise.  No parameters
  public
  boolean	getHaveBathroomsBeenCleaned()
  {
    return haveBathroomsBeenCleaned_;
  }

  //  PURPOSE:  To return 'true' if the papers have been straightened, or
  //  'false' otherwise.  No parameters
  public
  boolean	getHavePapersBeenStraightened()
  {
    return havePapersBeenStraightened_;
  }

  //  III.  Mutators:
  //  PURPOSE:  To note that the floors have been cleaned.  No parameters.
  //  No return value.
  public
  void		setHaveFloorsBeenCleaned()
  {
    if (!getHaveFloorsBeenCleaned())
    {
      haveFloorsBeenCleaned_ = true;
      numCleanedItems_++;
    }
  }

  //  PURPOSE:  To note that the dishes have been cleaned.  No parameters.
  //  No return value.
  public
  void		setHaveDishesBeenCleaned()
  {
    if (!getHaveDishesBeenCleaned())
    {
      haveDishesBeenCleaned_ = true;
      numCleanedItems_++;
    }
  }

  //  PURPOSE:  To note that the laundry has been cleaned.  No parameters.
  //  No return value.
  public
  void		setHasLaundryBeenCleaned()
  {
    if (!getHasLaundryBeenCleaned())
    {
      hasLaundryBeenCleaned_ = true;
      numCleanedItems_++;
    }
  }

  //  PURPOSE:  To note that the bathrooms have been cleaned.  No parameters.
  //  No return value.
  public
  void		setHaveBathroomsBeenCleaned()
  {
    if  (!getHaveBathroomsBeenCleaned())
    {
      haveBathroomsBeenCleaned_ = true;
      numCleanedItems_++;
    }
  }

  //  PURPOSE:  To note that the papers have been straightended.  No parameters.
  //  No return value.
  public
  void		setHavePapersBeenStraightened()
  {
    if (!getHavePapersBeenStraightened())
    {
      havePapersBeenStraightened_ = true;
      numCleanedItems_++;
    }
  }

  //  IV.  Main and misc. methods of class:
  //  PURPOSE:  To describe the cleanliness of all items.  No parameters.
  //  No return value.
  public
  void		describe		()
  {
    switch (numCleanedItems_)
    {
    case 0 :
      System.out.println("You have not cleaned anything, you lazy-ass!");
      break;

    case 5 :
      System.out.println("You have cleaned *everything*!  " +
                        "Enjoy your fresh, clean house!");
      break;

    default :
      {
        StringBuilder	itemListStr	= new StringBuilder();
        int		toMentionCount	= numCleanedItems_;

        if  (getHaveFloorsBeenCleaned())
	{
          itemListStr.append("floors");
          toMentionCount	= decrementCount(toMentionCount, itemListStr);
        }

        if (getHaveDishesBeenCleaned())
	{
          itemListStr.append("dishes");
          toMentionCount	= decrementCount(toMentionCount, itemListStr);
        }

        if (getHasLaundryBeenCleaned())
	{
          itemListStr.append("laundry");
          toMentionCount	= decrementCount(toMentionCount, itemListStr);
        }

        if (getHaveBathroomsBeenCleaned())
	{
          itemListStr.append("bathrooms");
          toMentionCount	= decrementCount(toMentionCount, itemListStr);
        }

        if (getHavePapersBeenStraightened())
	{
          itemListStr.append("papers");
          toMentionCount	= decrementCount(toMentionCount, itemListStr);
        }

        System.out.printf("Enjoy your house with its clean %s!\n",
        		  itemListStr.toString()
			 );
      }
      break;
    }
  }

  //  V. Protected methods:
  //  PURPOSE:  To decrement 'toMentionCount' and revise 'itemListStrRef'
  //	according to how many more items are to be listed.  Returns
  //	revised value of 'toMentionCount'.
  private
  int		decrementCount	(int		toMentionCount,
		 		 StringBuilder	itemListStrRef
				)
  {
    switch (toMentionCount)
    {
    case 1:
      break;

    case 2:
      itemListStrRef.append(" and ");
      break;

    default:
      itemListStrRef.append(", ");
      break;
    }

    toMentionCount--;
    return(toMentionCount);
  }

  //  I.  Member vars:
  //  PURPOSE:  To keep track of whether or not the floors have been cleaned.
  private
  boolean	haveFloorsBeenCleaned_		= false;

  //  PURPOSE:  To keep track of whether or not the dishes have been cleaned.
  private
  boolean	haveDishesBeenCleaned_		= false;

  //  PURPOSE:  To keep track of whether or not the laundry has been cleaned.
  private
  boolean	hasLaundryBeenCleaned_		= false;

  //  PURPOSE:  To keep track of whether or not the bathrooms have been cleaned.
  private
  boolean	haveBathroomsBeenCleaned_	= false;

  //  PURPOSE:  To keep track of whether or not the papers have been
  //  straightened.
  private
  boolean	havePapersBeenStraightened_	= false;

  //  PURPOSE:  To keep track of the number of different things that have
  //  been cleaned.
  private
  int		numCleanedItems_		= 0;

}
