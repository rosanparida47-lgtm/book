
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="issue")
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String date;

    public Issue(){}

    public Issue(String date) {
        this.date = date;
    }

    public int getId() {
        return id;
        
    }

    public String getDate() {
        return date;
    }
}