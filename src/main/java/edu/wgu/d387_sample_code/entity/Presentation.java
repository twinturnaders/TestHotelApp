package edu.wgu.d387_sample_code.entity;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.time.LocalDateTime;



@Entity
public class Presentation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String title;
    private LocalDateTime presentationDateTime;

    public Presentation() {}

    public Presentation(long id, String title, LocalDateTime presentationDateTime) {
        this.id = id;
        this.title = title;
        this.presentationDateTime = presentationDateTime;
    }

    public Presentation (String title, LocalDateTime presentationDateTime ) {
        this.title = title;
        this.presentationDateTime = presentationDateTime;


    }


    public String getName() {
        return title;
    }

    public void setName(String name) {
        this.title = name;
    }

    public LocalDateTime getPresentationDateTime() {
        return presentationDateTime;
    }

    public void setPresentationDateTime(LocalDateTime presentationDateTime) {
        this.presentationDateTime = presentationDateTime;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


}
