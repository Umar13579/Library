public class Librarian extends Individual{

//Instance Variables
   private String librarianId;
   private double salary;
   private User user;
   
//Constructors
   public Librarian(String name, String contact, String librarianId, double salary){
      super(name, contact);
      
      if (librarianId == null || librarianId.equals("")) {
         throw new IllegalArgumentException("Librarian name must be provided");      
      }
      if (librarianId == null || librarianId.equals("")) {
         throw new IllegalArgumentException("Librarian Id must be provided");      
      }
      if (salary < 0) {
         throw new IllegalArgumentException("Librarian salary must be provided and msut be a positive number");      
      }
      this.librarianId = librarianId;
      this.salary = salary;
      this.user = new User();
   }
   
   public Librarian(Librarian librarian){
      this(librarian.getName(), librarian.getContact(), librarian.getLibrarianId(), librarian.getSalary());
      this.user = librarian.getUser();
   }
   
   public Librarian(){
      this(" ", " ", " ", 0);
      this.user = new User();
   }

//Accessors
   public String getLibrarianId() { 
      return this.librarianId; 
   }
   public double getSalary() { 
      return this.salary; 
   }
   public User getUser(){
      return this.user;
   }
   
 
//Mutators   
   public void setLibrarianName(String librarianId) {
      if (librarianId == null || librarianId.equals("")) {
         throw new IllegalArgumentException("Librarian ID must be provided");      
      }
      this.librarianId = librarianId;
   }
   public void setSalary(double salary) {
      if (salary < 0) {
         throw new IllegalArgumentException("Librarian salary must be provided and msut be a positive number");      
      }
      this.salary = salary;
   }
   public void setLibrarianId(String id) {
      if (id == null || id.equals("")) {
         throw new IllegalArgumentException("Librarian ID must be provided");      
      }
      this.librarianId = id;
   }
   public void setUser(User user){
      this.user = user;
   }
   
//Special
   public String toString(){
      String result = "";
      result+= "Name: " + super.getName() + "\n" +
            "Contact: " + super.getContact() + "\n" +
            "Id: " + this.getLibrarianId() + "\n" +
            "Salary: " + String.format("$%.2f",this.getSalary()) + "\n";
      return result;
   }
}