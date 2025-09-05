public class User{

//Instance Variables
   private String userName;
   private String userPassword;
   
//Constructors
   public User(String userName, String userPassword){
      if (userName == null || userName.equals("")) {
         throw new IllegalArgumentException("User name must be provided");      
      }
      if (userPassword == null || userPassword.equals("")) {
         throw new IllegalArgumentException("User password must be provided");      
      }
      this.userName = userName;
      this.userPassword = userPassword;
   }
   
   public User(User user){
      this(user.getUserName(), user.getUserPassword());
   }
   
   public User(){
      this(" ", " ");
   }

//Accessors
   public String getUserName() { 
      return this.userName; 
   }
   public String getUserPassword() { 
      return this.userPassword; 
   }
   
 
//Mutators   
   public void setUserName(String userName) {
      if (userName == null || userName.equals("")) {
         throw new IllegalArgumentException("User name must be provided");      
      }
      this.userName = userName;
   }
   public void setUserPassword(String userPassword) {
      if (userPassword == null || userPassword.equals("")) {
         throw new IllegalArgumentException("User password must be provided");      
      }
      this.userPassword = userPassword;
   }
}