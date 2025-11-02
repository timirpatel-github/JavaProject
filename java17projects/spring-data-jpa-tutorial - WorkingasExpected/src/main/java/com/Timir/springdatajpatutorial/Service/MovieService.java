package com.Timir.springdatajpatutorial.Service;

import com.Timir.springdatajpatutorial.entity.Movie;
import com.Timir.springdatajpatutorial.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public void importMovies(String filePath) {
        List<Movie> movies = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            // read and discard the first line (CSV header)
            br.readLine();
            String line; int count =0;
            while ((line = br.readLine()) != null && count <11) {
                count++;
                String[] arr =  line.split(",(?=(?:[^\"]*\"[^\"]*\")*(?![^\"]*\"))");
                if (arr.length < 3) {
                    System.err.println("Error: CSV file format is incorrect.");
                    continue;
                }
                int id = Integer.parseInt(arr[0]);
                String title ="";
                if (arr.length>1){
                     title = arr[1].replaceAll("\"", ""); // remove double quotes from Title field
                    if (title.contains(",")) { title = "\"" + title + "\""; }
                }
                String yearValue = arr[2];
                int  year = "NULL".equals(yearValue) ? 0 :  Integer.parseInt(yearValue);
               // movie.setYear(year);
                Movie movie = new Movie(id,title,year);
                movies.add(movie);
            }
        } catch (IOException e) {   e.printStackTrace();  }
        movieRepository.saveAll(movies);
    }
}
