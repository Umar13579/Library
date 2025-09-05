import javax.swing.JOptionPane;

public class ImplementLibrary {
   public static void main(String[] args) {
   
      Borrower[] borrowers = new Borrower[100];
      int[] borrowerIndex = {0};
      
      Librarian[] librarians = new Librarian[100];
      int[] librarianIndex = {0};
      
      Book[] books = new Book[100];
      int[] bookIndex = {0};
      
      Transaction[] transactions = new Transaction[100];
      int[] transactionIndex = {0};
      
      mainMenu(borrowers, librarians, books, transactions, borrowerIndex, librarianIndex, bookIndex, transactionIndex);
      
   }
   
   //main menu
   public static void mainMenu(Borrower[] borrowers, Librarian[] librarians, Book[] books, Transaction[] transactions, int[] borrowerIndex, int[] librarianIndex, int[] bookIndex, int[] transactionIndex){
   
      String selectedOption = "";
      Librarian[] currentUser = new Librarian[1];
      currentUser[0] = new Librarian();
      
      do{
         String menu = JOptionPane.showInputDialog(null, 
            "**Library System**\n Welcome " + currentUser[0].getName() + "\n\n" +
            "(1) Librarian\n" + 
            "(2) Book\n" +
            "(3) Borrower\n" +
            "(Q) Quit" + 
            "\n\nPlease enter the number or letter of your choice to select menu items (Case sensitive)");
      
         switch(menu){
            case "1":
               selectedOption = "1";
               do{
                  selectedOption = librarianMenu(borrowers, librarians, currentUser, books, transactions, borrowerIndex, librarianIndex, bookIndex, transactionIndex);
               }while(!selectedOption.equals("B"));
            
               break;
            case "2":
               selectedOption = "2";
               if(!currentUser[0].getName().equals(" ")){
                  do{
                     selectedOption = bookMenu(borrowers, librarians, currentUser, books, transactions, borrowerIndex, librarianIndex, bookIndex, transactionIndex);
                  }while(!selectedOption.equals("B"));
               }
               else if(currentUser[0].getName().equals(" ")){
                  JOptionPane.showMessageDialog(null,"Go to Librarian and login first");
               }
               break;
            case "3":
               if(!currentUser[0].getName().equals(" ")){
                  selectedOption = "3";
                  do{
                     selectedOption = borrowerMenu(borrowers, librarians, currentUser, books, transactions, borrowerIndex, librarianIndex, bookIndex, transactionIndex);
                  }while(!selectedOption.equals("B"));
               }
               else if(currentUser[0].getName().equals(" ")){
                  JOptionPane.showMessageDialog(null,"Go to Librarian and login first");
               }
               break;
            case "Q":
               selectedOption = "Q";
               break;
            default:
               JOptionPane.showMessageDialog(null,"You have entered an invalid value");  
         }
      
      }while(!selectedOption.equals("Q"));
   }
      
   // librarian menu
   public static String librarianMenu(Borrower[] borrowers, Librarian[] librarians, Librarian[] currentUser, Book[] books, Transaction[] transactions, int[] borrowerIndex, int[] librarianIndex, int[] bookIndex, int[] transactionIndex){
   
      String selectedOption = "";
      
      String menu = JOptionPane.showInputDialog(null, 
         "**Librarian**\n\n" +
         "(1) Register Librarian\n" + 
         "(2) Login Librarian\n" +
         "(3) Print all Librarians\n" +
         "(B) Back" +
         "\n\nPlease enter the letter or number of your choice");
      
      switch(menu){
         case "1":
            selectedOption = "1";
            addLibrarian(librarians, librarianIndex);
            librarianIndex[0]++;
            break;
         case "2":
            selectedOption = "2";
            if(librarians[0] != null){
               login(librarians, librarianIndex, currentUser);
            }
            else{
               JOptionPane.showMessageDialog(null,"No users exist");
            }
            break;
         case "3":
            selectedOption = "3";
            if(librarians[0] != null){
               displayLibrarians(librarians, librarianIndex);
            }
            else{
               JOptionPane.showMessageDialog(null,"No users exist");
            }
            break;
         case "B":
            selectedOption = "B";
            break;
         default:
            JOptionPane.showMessageDialog(null,"You have entered an invalid value");  
      }
      
      return selectedOption;
   }
   
   //book menu
   public static String bookMenu(Borrower[] borrowers, Librarian[] librarians, Librarian[] currentUser, Book[] books, Transaction[] transactions, int[] borrowerIndex, int[] librarianIndex, int[] bookIndex, int[] transactionIndex){
   
      String selectedOption = "";
   
      String menu = JOptionPane.showInputDialog(null, 
         "**Book**\n\n" + 
         "(1) Add a book\n" +
         "(2) Remove a book\n" +
         "(3) Search a book\n" +
         "(4) Print all books\n" +
         "(B) Back" + 
         "\n\nPlease enter the letter or number of your choice");
      
      switch(menu){
         case "1":
            selectedOption = "1";
            addBook(books, bookIndex);
            bookIndex[0]++;
            checkDuplicateBook(books, bookIndex);
            break;
         case "2":
            selectedOption = "2";
            if(bookIndex[0] != 0){
               removeBook(books, bookIndex);
            }
            else if(bookIndex[0] == 0){
               JOptionPane.showMessageDialog(null, "There are no books");
            }
            break;
         case "3":
            do{
               selectedOption = searchBookMenu(borrowers, librarians, books, borrowerIndex, librarianIndex, bookIndex);
            }while(!selectedOption.equals("B"));
            selectedOption = "3";
            break;
         case "4":
            selectedOption = "4";
            if(bookIndex[0] != 0){
               displayBooks(books, bookIndex);
            }
            else if(bookIndex[0] == 0){
               JOptionPane.showMessageDialog(null, "There are no books");
            }
            break;
         case "B":
            selectedOption = "B";
            break;
         default:
            JOptionPane.showMessageDialog(null,"You have entered an invalid value");  
      }
      
      return selectedOption;
   }
   
   //Search book menu
   public static String searchBookMenu(Borrower[] borrowers, Librarian[] librarians, Book[] books, int[] borrowerIndex, int[] librarianIndex, int[] bookIndex){
   
      String selectedOption = "";
   
      String menu = JOptionPane.showInputDialog(null, 
         "**Search book**\n\n" +
         "(1) Search by title\n" + 
         "(2) Search by author\n" + 
         "(3) Search by ISBN\n" + 
         "(4) Search by category\n" + 
         "(5) Search by genre\n" +  
         "(B) Back" +
         "\n\nPlease enter the letter or number of your choice");
      
      switch(menu){
         case "1":
            selectedOption = "1";
            displayBooksTitle(books, bookIndex);
            break;
         case "2":
            selectedOption = "2";
            displayBooksAuthor(books, bookIndex);
            break;
         case "3":
            selectedOption = "3";
            displayBooksISBN(books, bookIndex);
            break;
         case "4":
            selectedOption = "4";
            displayBooksCategory(books, bookIndex);
            break;
         case "5":
            selectedOption = "5";
            displayBooksGenre(books, bookIndex);
            break;
         case "B":
            selectedOption = "B";
            break;
         default:
            JOptionPane.showMessageDialog(null,"You have entered an invalid value");  
      }
      
      return selectedOption;
   }
   
   // borrower menu
   public static String borrowerMenu(Borrower[] borrowers, Librarian[] librarians, Librarian[] currentUser, Book[] books, Transaction[] transactions, int[] borrowerIndex, int[] librarianIndex, int[] bookIndex, int[] transactionIndex){
   
      String selectedOption = "";
   
      String menu = JOptionPane.showInputDialog(null, 
         "**Borrower**\n\n" +
         "(1) Add Borrower\n" + 
         "(2) Borrow Book\n" +
         "(3) Return book\n" +
         "(4) Print all Transactions\n" +
         "(B) Back" +
         "\n\nPlease enter the letter or number of your choice");
      
      switch(menu){
         case "1":
            selectedOption = "1";
            addBorrower(borrowers, borrowerIndex);
            borrowerIndex[0]++;
            break;
         case "2":
            if(borrowerIndex[0] != 0){
               selectedOption = "2";
               borrowBook(borrowers, books, transactions, transactionIndex, borrowerIndex, bookIndex);
            }
            else{
               JOptionPane.showMessageDialog(null, "There are no borrowers");
            }
            break;
         case "3":
            selectedOption = "3";
            if(transactionIndex[0] != 0){
               returnBook(borrowers, books, transactions, transactionIndex, borrowerIndex, bookIndex);
            }
            else{
               JOptionPane.showMessageDialog(null, "There are no transactions");
            }
            break;
         case "4":
            selectedOption = "4";
            if(transactionIndex[0] != 0){
               displayTransactions(transactions, transactionIndex);
            }
            else{
               JOptionPane.showMessageDialog(null, "There are no transactions");
            }
            break;
         case "B":
            selectedOption = "B";
            break;
         default:
            JOptionPane.showMessageDialog(null,"You have entered an invalid value");  
      }
      return selectedOption;
   }
   
   //Librarian section
   //add librarian
   public static void addLibrarian(Librarian[] librarian, int[] librarianIndex){
   
      librarian[librarianIndex[0]] = new Librarian();
      boolean check = false;
      
      //name
      do{
         try{
            librarian[librarianIndex[0]].setName(JOptionPane.showInputDialog(null, "Enter the librarian's name"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //contact
      do{
         try{
            librarian[librarianIndex[0]].setContact(JOptionPane.showInputDialog(null, "Enter the librarian's contact phone number"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //Id
      do{
         try{
            librarian[librarianIndex[0]].setLibrarianId(JOptionPane.showInputDialog(null, "Enter the librarian's ID"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //Salary
      do{
         try{
            librarian[librarianIndex[0]].setSalary(Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the librarian's salary in USD")));
            check = true;
         }
         catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Enter a number for the salary");
            check = false;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //username
      do{
         try{
            librarian[librarianIndex[0]].getUser().setUserName(JOptionPane.showInputDialog(null, "Enter the librarian's username"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //password
      do{
         try{
            librarian[librarianIndex[0]].getUser().setUserPassword(JOptionPane.showInputDialog(null, "Enter the librarian's password"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
   }
   
   //login
   public static void login(Librarian[] librarians, int[] librarianIndex, Librarian[] currentUser){
      currentUser[0] = new Librarian();
      String username = "";
      String password = "";
      boolean check = false;
      int index = 0;
      
      //login username
      do{
         try{
            username = (JOptionPane.showInputDialog(null, "Username"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //login password
      do{
         try{
            password = (JOptionPane.showInputDialog(null, "Password"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      check = false;
      for(int i = 0; i < librarianIndex[0]; i++){
         if(librarians[i].getUser().getUserName().equals(username) && librarians[i].getUser().getUserPassword().equals(password)){
            check = true;
            index = i;
         }
      }
      if(check){
         JOptionPane.showMessageDialog(null, "Login successful");
         currentUser[0] = librarians[index];
      }
      else if(!check){
         JOptionPane.showMessageDialog(null, "No user with the specified username and password");
      }
   }
   
   //display all librarians
   public static void displayLibrarians(Librarian[] librarians, int[] librarianIndex){
      String result = "";
   
      for(int i = 0; i < librarianIndex[0]; i++){
         result += librarians[i].toString() + "\n";
      }
      JOptionPane.showMessageDialog(null, result);
   }
   
   //Book section
   //add book
   public static void addBook(Book[] book, int[] bookIndex){
   
      book[bookIndex[0]] = new Book();
      boolean check = false;
      
      //title
      do{
         try{
            book[bookIndex[0]].setTitle(JOptionPane.showInputDialog(null, "Enter the book's title"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //author
      do{
         try{
            book[bookIndex[0]].setAuthor(JOptionPane.showInputDialog(null, "Enter the book's author"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //ISBN
      do{
         try{
            book[bookIndex[0]].setISBN(JOptionPane.showInputDialog(null, "Enter the book's ISBN"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //quantity
      do{
         try{
            book[bookIndex[0]].setQuantity(Integer.parseInt(JOptionPane.showInputDialog(null, "Enter the book's quantity")));
            check = true;
         }
         catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Enter a number for the quantity");
            check = false;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //category
      do{
         try{
            book[bookIndex[0]].setCategory(JOptionPane.showInputDialog(null, "Enter the book's category"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //Genre
      do{
         try{
            book[bookIndex[0]].setGenre(JOptionPane.showInputDialog(null, "Enter the book's genre"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
   }
   
   //duplicate book check
   public static void checkDuplicateBook(Book[] book, int[] bookIndex){
   
      for(int i = 0; i < bookIndex[0]-1; i++){  
         if(book[i].getTitle().equals(book[(bookIndex[0]-1)].getISBN())){
            book[i].setQuantity(book[i].getQuantity() + book[(bookIndex[0]-1)].getQuantity());
            bookIndex[0]--;
         }
      }
   }
   
   //remove book
   public static void removeBook(Book[] book, int[] bookIndex){
      String isbn = "";
      int quantity = 0;
      boolean check = false;
      
      do{
         check = true;
         isbn = JOptionPane.showInputDialog(null, "Enter the ISBN of the book to be removed");
         if(isbn == null || isbn.equals("")){
            JOptionPane.showMessageDialog(null, "ISBN cannot be blank");
            check = false;
         }
      }while(check == false);
   
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getISBN().equals(isbn)){ 
            do{ 
               try{
                  quantity = Integer.parseInt(JOptionPane.showInputDialog(null, ("There are " + book[i].getQuantity() + " copies of the book\n\nHow many do you want to remove")));
                  check = true;
               }
               catch(NumberFormatException e){
                  JOptionPane.showMessageDialog(null, "Enter a number for the fine");
                  check = false;
               }
               catch(IllegalArgumentException e){
                  JOptionPane.showMessageDialog(null, e.getMessage());
                  check = false;
               }
            }while(check == false);
            if(quantity < book[i].getQuantity()){
               book[i].setQuantity(book[i].getQuantity() - quantity);
            }
            else if(quantity == book[i].getQuantity()){
               for(int x = i; x < bookIndex[0]; x++){
                  book[x] = book[x+1];
               }
               bookIndex[0]--;
            }
            else if(quantity > book[i].getQuantity()){
               JOptionPane.showMessageDialog(null, "The quantity entered is greater than the number of copies available");
            }
         
         }
      }
   }
   
   //print all books
   public static void displayBooks(Book[] book, int[] bookIndex){
      String result = "";
   
      for(int i = 0; i < bookIndex[0]; i++){
         result += book[i].toString() + "\n\n";
      }
      JOptionPane.showMessageDialog(null, result);
   }
   
   //search books section
   //search by title
   public static void displayBooksTitle(Book[] book, int[] bookIndex){
      String result = "";
      String copy = "";
      boolean check = false;
      
      do{
         copy = JOptionPane.showInputDialog(null, "Enter the title");
         if(copy.equals("") || copy == null){
            check =false;
            JOptionPane.showMessageDialog(null, "Error, input cannot be blank.");
         }
         else{
            check = true;
         }
      }while(check == false);
      
      check = false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getTitle().equals(copy)){
            result += book[i].toString() + "\n\n";
            check = true;
         }
      }
      if(!check){
         result = "No books found.";
      }
      JOptionPane.showMessageDialog(null, result);
   }
   
   //search by author
   public static void displayBooksAuthor(Book[] book, int[] bookIndex){
      String result = "";
      String copy = "";
      boolean check = false;
      
      do{
         copy = JOptionPane.showInputDialog(null, "Enter the author");
         if(copy.equals("") || copy == null){
            check =false;
            JOptionPane.showMessageDialog(null, "Error, input cannot be blank.");
         }
         else{
            check = true;
         }
      }while(check == false);
   
      check = false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getAuthor().equals(copy)){
            result += book[i].toString() + "\n\n";
            check = true;
         }
      }
      if(!check){
         result = "No books found.";
      }
      
      JOptionPane.showMessageDialog(null, result);
   }
   
   //search by ISBN
   public static void displayBooksISBN(Book[] book, int[] bookIndex){
      String result = "";
      String copy = "";
      boolean check = false;
      
      do{
         copy = JOptionPane.showInputDialog(null, "Enter the ISBN");
         if(copy.equals("") || copy == null){
            check =false;
            JOptionPane.showMessageDialog(null, "Error, input cannot be blank.");
         }
         else{
            check = true;
         }
      }while(check == false);
   
      check = false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getISBN().equals(copy)){
            result += book[i].toString() + "\n\n";
            check = true;
         }
      }
      if(!check){
         result = "No books found.";
      }      
      JOptionPane.showMessageDialog(null, result);
   }
   
   //search by category
   public static void displayBooksCategory(Book[] book, int[] bookIndex){
      String result = "";
      String copy = "";
      boolean check = false;
      
      do{
         copy = JOptionPane.showInputDialog(null, "Enter the category");
         if(copy.equals("") || copy == null){
            check =false;
            JOptionPane.showMessageDialog(null, "Error, input cannot be blank.");
         }
         else{
            check = true;
         }
      }while(check == false);
   
      check = false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getCategory().equals(copy)){
            result += book[i].toString() + "\n\n";
            check = true;
         }
      }
      if(!check){
         result = "No books found.";
      }
      JOptionPane.showMessageDialog(null, result);
   }
   
   //search by genre
   public static void displayBooksGenre(Book[] book, int[] bookIndex){
      String result = "";
      String copy = "";
      boolean check = false;
      
      do{
         copy = JOptionPane.showInputDialog(null, "Enter the genre");
         if(copy.equals("") || copy == null){
            check =false;
            JOptionPane.showMessageDialog(null, "Error, input cannot be blank.");
         }
         else{
            check = true;
         }
      }while(check == false);
   
      check = false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getGenre().equals(copy)){
            result += book[i].toString() + "\n\n";
            check = true;
         }
      }
      if(!check){
         result = "No books found.";
      }
      JOptionPane.showMessageDialog(null, result);
   }
   
   
   //Borower section
   //add borrower
   public static void addBorrower(Borrower[] borrower, int[] borrowerIndex){
   
      borrower[borrowerIndex[0]] = new Borrower();
      boolean check = false;
      
      //name
      do{
         try{
            borrower[borrowerIndex[0]].setName(JOptionPane.showInputDialog(null, "Enter the borrower's name"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //contact
      do{
         try{
            borrower[borrowerIndex[0]].setContact(JOptionPane.showInputDialog(null, "Enter the borrower's contact phone number"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //Id
      do{
         try{
            borrower[borrowerIndex[0]].setMembershipID(JOptionPane.showInputDialog(null, "Enter the borrower's ID"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
   } 
   
   //borrow book
   public static void borrowBook(Borrower[] borrower, Book[] book, Transaction[] transaction, int[] transactionIndex, int[] borrowerIndex, int[] bookIndex){
      String id = "";
      String isbn = "";
      Book bookCopy;
      Borrower borrowerCopy;
      boolean check = false;
      transaction[transactionIndex[0]] = new Transaction();
   
      do{
         try{
            id = (JOptionPane.showInputDialog(null, "Enter the ID of the borrower who is borrowing a book"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      do{
         try{
            isbn = (JOptionPane.showInputDialog(null, "Enter the book's ISBN"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      check = false;
      for(int i = 0; i < borrowerIndex[0]; i++){
         if(borrower[i].getMembershipID().equals(id)){
            transaction[transactionIndex[0]].setBorrower(borrower[i]);
            check = true;
         }
      }
      
      if(check == false){
         JOptionPane.showMessageDialog(null, "Borrower with that id does not exist");
      }
      
      check =false;
      for(int i = 0; i < bookIndex[0]; i++){
         if(book[i].getISBN().equals(isbn)){
            if(book[i].getQuantity() > book[i].getBorrowed())
            {
               transaction[transactionIndex[0]].setBook(book[i]);
               book[i].setBorrowed(book[i].getBorrowed()+1);
               check = true;
            }
            else if(book[i].getQuantity() == book[i].getBorrowed()){
               check = false;
               JOptionPane.showMessageDialog(null, "All the specified books have been reserved");
            }
         }
         
         
      }
      
      if(check == false){
         JOptionPane.showMessageDialog(null, "Could not complete transaction check. Please retry.");
      }
       
      if (check == true){
         addTransaction(transaction, transactionIndex);
         transactionIndex[0]++;
      }
        
   }
   
   //return book
   public static void returnBook(Borrower[] borrower, Book[] book, Transaction[] transaction, int[] transactionIndex, int[] borrowerIndex, int[] bookIndex){
      String id = "";
      String isbn = "";
      boolean check = false;
   
      do{
         try{
            id = (JOptionPane.showInputDialog(null, "Enter the ID of the borrower who is returning a book"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      do{
         try{
            isbn = (JOptionPane.showInputDialog(null, "Enter the book's ISBN"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      check=false;
      for(int i = 0; i < transactionIndex[0]; i++){
         if(transaction[i].getBook().getISBN().equals(isbn) && transaction[i].getBorrower().getMembershipID().equals(id)){
            JOptionPane.showMessageDialog(null, "The book was brrowed on " + transaction[i].getDate() + "\nCharge " + String.format("$%.2f",transaction[i].getFine()) + " if book was late by 30 days");
            transactionIndex[0]--;
            for(int x = i; x < transactionIndex[0]; x++){
               transaction[x] = transaction[x+1];
            }
            check = true;
         }
         
         }
      if(check == false){
            JOptionPane.showMessageDialog(null, "A person with that ID did not borrow that book");
            }
      if(check == true){
         for(int i = 0; i < bookIndex[0]; i++){
            if(book[i].getISBN().equals(isbn)){
               book[i].setBorrowed(book[i].getBorrowed()-1);
            }
         }
      }
   }
   
   //add transaction
   public static void addTransaction(Transaction[] transaction, int[] transactionIndex){
      boolean check = false;
      
      //date
      do{
         try{
            transaction[transactionIndex[0]].setDate(JOptionPane.showInputDialog(null, "Enter the transaction's date"));
            check = true;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
      //fine
      do{
         try{
            transaction[transactionIndex[0]].setFine(Double.parseDouble(JOptionPane.showInputDialog(null, "Enter the fine in USD if book is later than 30 days")));
            check = true;
         }
         catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, "Enter a number for the fine");
            check = false;
         }
         catch(IllegalArgumentException e){
            JOptionPane.showMessageDialog(null, e.getMessage());
            check = false;
         }
      }while(check == false);
      
   } 
   
   //print transactions
   public static void displayTransactions(Transaction[] transaction, int[] transactionIndex){
      String result = "";
   
      for(int i = 0; i < transactionIndex[0]; i++){
         result += transaction[i].toString() + "\n";
      }
      JOptionPane.showMessageDialog(null, result);
   }
}