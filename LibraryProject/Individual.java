public abstract class Individual {
   private String name;
   private String contact;

   public Individual() {}

   public Individual(String n, String c) {
      if (n == null || n.equals("")) {
         throw new IllegalArgumentException("Name must be provided");      
      }
      if (c == null || c.equals("")) {
         throw new IllegalArgumentException("Contact Phone number must be provided");      
      }
      this.name = n;
      this.contact = c;
   }

   public String getName() {
      return this.name;
   }

   public String getContact() {
      return this.contact;
   }

   public void setName(String n) {
   if (n == null || n.equals("")) {
         throw new IllegalArgumentException("Name must be provided");      
      }
      this.name = n;
   }

   public void setContact(String c) {
   if (c == null || c.equals("")) {
         throw new IllegalArgumentException("Contact Phone number must be provided");      
      }
      this.contact = c;
   }
}