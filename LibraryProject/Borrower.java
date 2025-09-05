public class Borrower extends Individual{

//Instance Variables
   private String membershipID;
   private int borrowedCount = 0;
   
//Constructors
   public Borrower(String name, String contact, String membershipID){
      super(name, contact);
      if (membershipID == null || membershipID.equals("")) {
         throw new IllegalArgumentException("Librarian ID must be provided");      
      }
      this.membershipID = membershipID;
   }
   
   public Borrower(Borrower borrower){
      super(borrower.getName(), borrower.getContact());
      
      
      
   }
   
   public Borrower(){
      this(" ", " ", " ");
   }

//Accessors
   public String getMembershipID() { 
      return this.membershipID; 
   }
   public int getBorrowedCount() { 
      return this.borrowedCount; 
   }
 
//Mutators   
   public void setMembershipID(String membershipID) {
      if (membershipID == null || membershipID.equals("")) {
         throw new IllegalArgumentException("Librarian ID must be provided");      
      }
      this.membershipID = membershipID;
   }
   
   public void setBorrowedCount(int count) {
      borrowedCount = count;
   }
   
}
