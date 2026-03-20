
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Library")
public class Library {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;

   private String username;
   private String Book;
   private String issuetable;


   public Library() {}

   public Library(String username, String book, String issuetable) {
       this.username = username;
       this.Book = book;
       this.issuetable = issuetable;
   }

   public int getId() {
       return id;
   }

   public String getUsername() {
       return username;
   }

   public String getBook() {
       return Book;
   }
   
    public String getIssuetable() {
         return issuetable;
    }

   public void setId(int id) {
       this.id = id;
   }

   public void setUsername(String username) {
       this.username = username;
   }

   public void setBook(String book) {
       this.Book = book;
   }

   public String getIssuetable() {
       return issuetable;
   }

   public void setIssuetable(String issuetable) {
       this.issuetable = issuetable;
   }

   public int getId() {
       return id;
   }

   public String getusername() {
       return username;
   }

   public String getBook() {
       return Book;
   }

   public String getIssuetable() {
       return issuetable;
   }

   public void setusername(String username) {
       this.username = username;
   }

   public void setBook(String book) {
       this.Book = book;
   }

   public void setIssuetable(String issuetable) {
       this.issuetable = issuetable;
   }
}