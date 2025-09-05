public class Transaction{

//Instance Variables
   private Book book;
   private Borrower borrower;
   private String date;
   private double fine;

//Constructors
   public Transaction(String date, double fine){
      this.borrower = new Borrower();
      this.book = new Book();
      if (fine < 0) {
         throw new IllegalArgumentException("fine must be provided and must be a positive number");      
      }
      if (date == null || date.equals("")) {
         throw new IllegalArgumentException("Date must be provided");      
      }
      this.date = date;
      this.fine = fine;
   }
   
   public Transaction(Transaction transaction){
      this(transaction.getDate(), transaction.getFine());
   }
   
   public Transaction(){
      this(" ", 1);
   }
   
   public Transaction(String date, double fine, Borrower borrower, Book book){
      this.borrower = new Borrower();
      this.book = new Book();
      if (fine < 0) {
         throw new IllegalArgumentException("fine be provided and must be a positive number");      
      }
      if (date == null || date.equals("")) {
         throw new IllegalArgumentException("Date must be provided");      
      }
      this.date = date;
      this.fine = fine;
   }
   
   
//Accessors
   public Book getBook() { 
      return this.book; 
   }
   public Borrower getBorrower() { 
      return this.borrower; 
   }
   public String getDate() { 
      return this.date; 
   }
   public double getFine() { 
      return this.fine; 
   }
   
 
//Mutators
   public void setBook(Book book) {
      this.book.setTitle(book.getTitle()) ;
      this.book.setAuthor(book.getAuthor()) ;
      this.book.setISBN(book.getISBN());
      this.book.setCategory(book.getCategory());
      this.book.setGenre(book.getGenre()) ;
      this.book.setQuantity(book.getQuantity());
      this.book.setBorrowed(book.getBorrowed());
   }
   
   public void setBorrower(Borrower borrower) {
      this.borrower.setName(borrower.getName()) ;
      this.borrower.setContact(borrower.getContact()) ;
      this.borrower.setMembershipID(borrower.getMembershipID());
   }
   
   public void setDate(String date) {
      if (date == null || date.equals("")) {
         throw new IllegalArgumentException("Date must be provided");      
      }
      this.date = date;
   }
   
   public void setFine(double fine) {
      if (fine < 0) {
         throw new IllegalArgumentException("fine be provided and must be a positive number");      
      }
      this.fine = fine;
   }
   
   //Special
   public String toString(){
      String result = "";
      result+= "Borrower ID: " + this.borrower.getMembershipID() + "\n" +
            "Borrowed Book ISBN: " + this.book.getISBN() + "\n" +
            "Date borrowed: " + this.getDate() + "\n" +
            "Fine if late by 30 days: " + String.format("$%.2f",this.getFine()) + "\n";
      return result;
   }

}