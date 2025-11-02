package com.Timir.springdatajpatutorial.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString(exclude = "movieBdir") //to avoid LazyInitializationException : could not intitalize proxy.

@Table(name = "tbl_producer" )
public class Producer {
    @Id
    @SequenceGenerator(
            name = "producer_sequence",
            sequenceName = "producer_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "producer_sequence"
    )
    private int producerId;
    private String name;
    private String url;
    private double budget;

    @OneToOne( //defined mapping relationship
            cascade = CascadeType.ALL, //invalid dataAccessapiusageException cant create the child object until parent created
            fetch = FetchType.LAZY,  //when you need child data then defined lazy only when needed
            optional = false  // when person object  is added to movie , producer relationship is one to one so by default is optional.
    )       //when make optional = false means producer is required to have when you insert the new movie.
    @JoinColumn( //defined foreign key
            name = "movie_id",
            referencedColumnName = "id"
    )
    private Movie movieBdir;

   // public void add(Producer producer) {    }
}
