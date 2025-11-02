package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.Service.MovieService;
import com.Timir.springdatajpatutorial.entity.Movie;
import com.Timir.springdatajpatutorial.entity.MovieExtension;
import com.Timir.springdatajpatutorial.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class MovieRepositoryTest {
   @Autowired
   private MovieRepository movieRepository;
   @Autowired
   private MovieService movieService;
   private static final String MOVIES_CSV_FILE = "src/test/resources/movies.csv";
    @Test
    public void testImportMovies() throws IOException {
        // Given
        String filePath = MOVIES_CSV_FILE ; // "C:/Users/Timir/IdeaProjects/spring-data-jpa-tutorial/src/test/resources/movies.csv"; // "src/test/resources/movies.csv";
        List<Movie> expectedMovies = new ArrayList<>();
       expectedMovies.add(new Movie(1, "Stonehenge Apocalypse", 2010));
       expectedMovies.add(new Movie(9, "10 Sekunden", 2008));
     // When i have commented to bring the file.
       // movieService.importMovies(filePath);

        // Then
        List<Movie> savedMovies = movieRepository.findAll();
       // assertTrue(savedMovies.size() == 2);
        assertTrue(savedMovies.contains(new Movie(1, "Stonehenge Apocalypse", 2010)));
        assertTrue(savedMovies.contains(new Movie(9, "10 Sekunden", 2008)));

    }
    @Test
    public void saveMovie(){
        Movie movie = Movie.builder().id(99).title("Timir").year(2024)   .build();
        movieRepository.save(movie);
    }
    @Test
    public void printAllMovies(){
        List<Movie> movieList = movieRepository.findAll();
        System.out.println("movieList = " + movieList);
    }
    @Test
    public void saveMovieWithMovieExtension() {
        MovieExtension me = MovieExtension.builder().genre("comedy").available(true).description("funny").build();
        Movie m = Movie.builder().id(101).title("durga re durgar").year(2022).movieExtension(me) .build();
        movieRepository.save(m);
    }
    @Test
    public void printMovieByTitle() {
        List<Movie> m =  movieRepository.findByTitle("Flashback");
        System.out.println("movies = " + m);
    }
    @Test
    public void printMovieByTitleContaining() {
        List<Movie> m = movieRepository.findByTitleContaining("Mr.");
        System.out.println("movies = " + m);
    }
    @Test
    public void printMovieBasedOnExtensionGenreName(){
        List<Movie> m =  movieRepository.findByMovieExtensionGenre("comedy");
        System.out.println("movies = " + m);
    }
    @Test
    public void printMovieByTitleAndYear() {
        Movie m =  movieRepository.findByTitleAndYear("The Last Haven" ,1986);
        System.out.println("movies = " + m);
    }
    @Test //using JPQL
    public void printgetMovieByTitle(){
        Movie m = movieRepository.getMovieBytitle("Pretextos");
        System.out.println("movie = " + m );
    }
    @Test //using Native SQL query
    public void printgetMovieByTitleNative() {
        Movie m = movieRepository.getMovieByTitleNative("A Show Of Force");
        System.out.println("movie = " + m);
    }
    @Test //using Native param SQL query
    public void printgetMovieByTitleNativeParam() {
        Movie m = movieRepository.getMovieByTitleNative("A Show Of Force");
        System.out.println("movie = " + m);
    }
    @Test //using spring Transaction
    public void printupdateMovieGenreByTitle() {
        movieRepository.updateMovieGenreByTitle("Romantic", true, "Sherlock Holmes");
    }

    @Test
    public void printMovieswithProducers(){ //bidirectional mapping is not working.. shoud see producers data in same block
        List<Movie> mv = movieRepository.findAll();
        System.out.println("movies with producer = " + mv);
    }

    private PersonRepository personRepository;
    @Test
    public void saveMovieWithPerson(){ // Many to one relationship
        Person pe = Person.builder().name("Manyto1createdByMovie").role("CAST").build();
        Movie m = Movie.builder().id(34).title("Manyto1FromMovie").year(2024).person(pe).build();
        movieRepository.save(m);
    }
    @Test
    public void findAllPagination(){
        Pageable firstPagewithThreeRecords =  PageRequest.of(0, 5);
        Pageable secondPageWithTwoRecords =   PageRequest.of(1,4);

        List<Movie> lstmovies = movieRepository.findAll(secondPageWithTwoRecords)  .getContent();
        long totalElements = movieRepository.findAll(secondPageWithTwoRecords)   .getTotalElements();//17
        long totalPages =   movieRepository.findAll(secondPageWithTwoRecords)    .getTotalPages();//5
        System.out.println("totalPages = " + totalPages);
        System.out.println("totalElements = " + totalElements);
        System.out.println("Movies = " + lstmovies);
    }

    @Test
    public void findAllSorting() {
        Pageable sortByTitle =
                PageRequest.of(
                        0,
                        2,
                        Sort.by("title")
                );
        Pageable sortByYearDesc =
                PageRequest.of(
                        0,
                        2,
                        Sort.by("year").descending()
                );

        Pageable sortByTitleAndYearDesc =
                PageRequest.of(
                        0,
                        2,
                        Sort.by("title")
                                .descending()
                                .and(Sort.by("year"))
                );

        List<Movie> mvs    = movieRepository.findAll(sortByTitle).getContent();
        System.out.println("movies = " + mvs);
    }

    @Test
    public void printfindByTitleContaining() {
        Pageable firstPageTenRecords =  PageRequest.of(0,10);
        List<Movie> mvss =   movieRepository.findByTitleContaining( "D", firstPageTenRecords).getContent();
        System.out.println("movies = " + mvss);
    }

}