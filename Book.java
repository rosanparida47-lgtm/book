

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String book;

    public int getId() {
        return id;
    }

    public String getBook() {
        return book;
    }

    public Book() {}

    public Book(String book) {
        this.book = book;
    }
}