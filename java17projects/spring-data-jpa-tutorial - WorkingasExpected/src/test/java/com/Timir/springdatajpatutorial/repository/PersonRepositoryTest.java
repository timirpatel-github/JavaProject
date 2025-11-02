package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Movie;
import com.Timir.springdatajpatutorial.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class PersonRepositoryTest {
    @Autowired
    private PersonRepository personRepository;

    @Test
    public void savePerson(){
        Movie movie1 = Movie.builder().id(22).title("addingmv1byPerson").year(2024).build();
        Movie movie2 = Movie.builder().id(23).title("addingmv2byPerson").year(2024).build();
        List<Movie> movieList = new ArrayList<>();
        movieList.add(movie1);
        movieList.add(movie2);
        //Person p = Person.builder().name("OneToManySample").role("CAST").movies(List.of(movie1,movie2)).build();
        Person p = Person.builder().name("OneToManyCreatedbyPerson").role("CAST")
               // .movies(movieList) //we comented this line when we fliped the code to implement manyto1 relationship
                .build();
        personRepository.save(p);
    }
}