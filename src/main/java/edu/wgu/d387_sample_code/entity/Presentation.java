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
    private Long id;

    private String title;
    private LocalDateTime presentationDateTime;


    public Presentation() { }

    public Presentation(String title, LocalDateTime presentationDateTime) {
        this.title = title;
        this.presentationDateTime = presentationDateTime;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }


    public LocalDateTime getPresentationDateTime() {
        return presentationDateTime;
    }
    public void setPresentationDateTime(LocalDateTime presentationDateTime) {
        this.presentationDateTime = presentationDateTime;
    }
}
