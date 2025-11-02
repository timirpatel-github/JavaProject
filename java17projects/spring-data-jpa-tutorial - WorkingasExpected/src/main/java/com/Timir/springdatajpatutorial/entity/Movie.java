package com.Timir.springdatajpatutorial.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Objects;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Setter
@Getter
//
@Table(name = "tbl_movie" ) // ,uniqueConstraints = @UniqueConstraint( name ="title_unique", columnNames = "title")
public class Movie {
    @Id
    @Column(nullable = false)
    private int id;
    private String title;
    private int  year;
@Embedded
    private MovieExtension movieExtension;

    @OneToOne (cascade = CascadeType.ALL ,mappedBy = "movieBdir" )//Bidirectional one to one mapping to producer
    private Producer producer;  //cascade added for distributor producer functionality

    @ManyToOne(cascade = CascadeType.ALL) //defining  many movies can have 1 artist/person.
    @JoinColumn(name ="person_Id" , referencedColumnName = "personId")
    private Person person;


    public Movie(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public int getYear() {
        return year;
    }
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        //if (!(o instanceof Movie movie)) return false;
        if (o == null || getClass() != o.getClass()) return false;
        Movie movie = (Movie) o;
        return Objects.equals(getId(), movie.getId())
                && Objects.equals(getTitle(), movie.getTitle())
                && Objects.equals(getYear(), movie.getYear());
    }
    @Override
    public int hashCode() {
        return Objects.hash(getId(), getTitle(), getYear());
    }

    @Override
    public String toString() {
        return "Movie{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", year=" + year +
                '}';
    }
}
