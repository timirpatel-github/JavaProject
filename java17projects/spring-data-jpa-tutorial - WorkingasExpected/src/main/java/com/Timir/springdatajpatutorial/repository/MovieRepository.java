package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface MovieRepository  extends JpaRepository<Movie,Integer> {
 List<Movie>  findByTitle(String title);
 List<Movie>  findByTitleContaining(String title);
 List<Movie>  findByYearNotNull();
 List<Movie>  findByMovieExtensionGenre(String genre);
 Movie findByTitleAndYear(String title, int year);
// using jpql. you write from class name not the table name and use properties as fieldnames using parameter 1
    @Query("select m from Movie m where m.title = ?1")
    Movie getMovieBytitle(String Titlename);

    //using native query
    @Query( value = "SELECT * FROM tbl_movie m where m.title = ?1", nativeQuery = true )
    Movie getMovieByTitleNative (String Titlename);
    //using param instead holder native query
    @Query( value = "SELECT * FROM tbl_movie m where m.title = :title", nativeQuery = true )
    Movie getMovieByTitleNativeNamedParam (@Param ("title") String Titlename);
    @Modifying
    @Transactional
    @Query( value = "update tbl_movie set me_genre = ?1 , me_available = ?2 where title = ?3", nativeQuery = true )
    int updateMovieGenreByTitle(String genretype, Boolean flag , String  Titlename);

    Page<Movie> findByTitleContaining(   String title,  Pageable pageable);

}
