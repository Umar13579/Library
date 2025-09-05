class Book {
   private String title;
   private String author;
   private String ISBN;
   private String category;
   private String genre;
   private int quantity;
   private int borrowed;

   public Book(String t, String a, String i, String c, String g, int q) {
      if (t == null || t.equals("")) {
         throw new IllegalArgumentException("Book title must be provided");      
      }
      if (a == null || a.equals("")) {
         throw new IllegalArgumentException("Book Author must be provided");      
      }
      if (i == null || i.equals("")) {
         throw new IllegalArgumentException("Book ISBN must be provided");      
      }
      if (c == null || c.equals("")) {
         throw new IllegalArgumentException("Book category must be provided");      
      }
      if (g == null || g.equals("")) {
         throw new IllegalArgumentException("Book gerne must be provided");      
      }
      if (q <= 0) {
         throw new IllegalArgumentException("Book quantity must be provided");      
      }
      this.title = t;
      this.author = a;
      this.ISBN = i;
      this.category = c;
      this.genre = g;
      this.quantity = q;
      this.borrowed = 0;
      
   }
   
   public Book(Book book){
   this.title = book.getTitle();
   this.author = book.getAuthor();
   this.ISBN = book.getISBN();
   this.category = book.getCategory();
   this.genre = book.getGenre();
   this.quantity = book.getQuantity();
   this.borrowed = book.getBorrowed();
   }
   
   public Book() {
      this(" ", " ", " ", " ", " ", 1);
   }

   public String getTitle() {
      return this.title;
   }

   public String getAuthor() {
      return this.author;
   }

   public String getISBN() {
      return this.ISBN;
   }

   public String getCategory() {
      return this.category;
   }

   public String getGenre() {
      return this.genre;
   }

   public int getQuantity() {
      return this.quantity;
   }
   
   public int getBorrowed() {
      return this.borrowed;
   }
   
   
   //Mutators
   public void setTitle(String t) {
      if (t == null || t.equals("")) {
         throw new IllegalArgumentException("Book title must be provided");      
      }
      this.title = t;
   }

   public void setAuthor(String a) {
      if (a == null || a.equals("")) {
         throw new IllegalArgumentException("Book author must be provided");  
      }    
      this.author = a;
   }

   public void setISBN(String i) {
   
      if (i == null || i.equals("")) {
         throw new IllegalArgumentException("Book ISBN must be provided");      
      }
      this.ISBN = i;
   }

   public void setCategory(String c) {
      if (c == null || c.equals("")) {
         throw new IllegalArgumentException("Book category must be provided");      
      }
      this.category = c;
   }

   public void setGenre(String g) {
      if (g == null || g.equals("")) {
         throw new IllegalArgumentException("Book genre must be provided");      
      }
      this.genre = g;
   }

   public void setQuantity(int q) {
      if (q <= 0) {
         throw new IllegalArgumentException("Book quantity must be provided and greater than 0");      
      }
      this.quantity = q;
   }
   
   public void setBorrowed(int b) {
      if (b < 0) {
         throw new IllegalArgumentException("Books borrowed must be 0 or greater than 0");      
      }
      this.borrowed = b;
   }
   
   //Special
   public String toString(){
      String result = "";
      result+= "Title: " + this.getTitle() + "\n" +
            "Author: " + this.getAuthor() + "\n" +
            "ISBN: " + this.getISBN() + "\n" +
            "Category: " + this.getCategory() + "\n" +
            "Genre: " + this.getGenre() + "\n" +
            "Quantity: " + this.getQuantity() + "\n" +
            "Borrowed: " + this.getBorrowed();
      return result;
   }
}