package com.real.matcher;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MatcherImpl implements Matcher {
    private static final Logger LOGGER = LoggerFactory.getLogger(MatcherImpl.class);

    private Map<Integer, Movie> movies;
    private Map<Integer, List<Person>> movieActors;
    private Map<String,Xbox> xboxMap;
    private Map<String, Integer> mediaIDs;
    public MatcherImpl(CsvStream moviesCsv, CsvStream actorsAndDirectorsCsv) {

        movies = new HashMap<>();
        movieActors = new HashMap<>();
        mediaIDs = new HashMap<>();
        // Process movies.csv
        moviesCsv.getDataRows().forEach(line -> {
            String[] arr = line.split(",(?=(?:[^\"]*\"[^\"]*\")*(?![^\"]*\"))");
            int id = Integer.parseInt(arr[0]);
            String title = arr[1];

            // enclose the title in double quotes if it contains a comma
            if (title.contains(",")) {   title = "\"" + title + "\"";    }
            // check if the year value is 'NULL' before parsing
            String yearValue = arr[2];
            int year = "NULL".equals(yearValue) ? 0 : Integer.parseInt(yearValue);

            Movie movie = new Movie(id, title, year);
            movies.put(id, movie);

        });
//
        // Process actors_and_directors.csv
        actorsAndDirectorsCsv.getDataRows().forEach(line -> {
            String[] arr = line.split(",");
            String name = arr[1];
            int movieid = Integer.parseInt(arr[0]);
            String role = arr[2];

            Person person = new Person(movieid, name, role);
            movieActors.computeIfAbsent(movieid, k -> new ArrayList<>()).add(person);
        });

    }
    @Override
    public List<IdMapping> match(DatabaseType databaseType, CsvStream externalDb) {
        List<IdMapping> idMappings = new ArrayList<>();

            externalDb.getDataRows().forEach(line -> {
                String[] arr = line.split(",(?=(?:[^\"]*\"[^\"]*\")*(?![^\"]*\"))");
                String title = arr[3];
                // enclose the title in double quotes if it contains a comma
                if (title.contains(",")) {
                    title = "\"" + title + "\"";
                }
                String actors = arr[15] == null ? "" : arr[15];
                String mediaId = arr[2];
                String originalReleaseDate = arr[4]; //row.get("OriginalReleaseDate");
                // parse the original release date and extract the year
                //LocalDate releaseDate = LocalDate.parse(originalReleaseDate, DateTimeFormatter.ofPattern("M/d/yyyy"));
                //int year = releaseDate.getYear();

                //String dateString = "1/23/2012 12:00:00 AM";
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("M/d/yyyy h:m:s a");
                LocalDateTime dateTime = LocalDateTime.parse(originalReleaseDate, formatter);
                // LocalDate date = LocalDate.parse(originalReleaseDate.substring(0, 10), formatter);
                int year = dateTime.getYear();
                // String mediaType = arr[5]; //row.get("MediaType");
                String director = arr[16] == null ? "" : arr[16];  //row.get("Director");
                Xbox xbox = new Xbox(title, actors, mediaId, originalReleaseDate, director);
                //xboxMap.put(mediaId, xbox);

                    if (actors.isEmpty()) {    return;      }
                    if (title.isEmpty()) {     return;     }
                    // find the corresponding movie in the internal database
                    Movie movie = null;
                    for (var m : movies.values()) {
                        if (m.getTitle().equals(title) && m.getYear() == year) {
                            movie = m;
                            break;
                        }
                    }
          //      LOGGER.info("MID: " + movie.getId() +  mediaId + "Title: " + title + ", actor: " + actors + ", ReleaseDate: " + originalReleaseDate);


                //else mediaIDs.get(xbox.getmediaId(),xbox.getTitle());


                if (movie != null) {
                    LOGGER.info("Found movie ID: " + movie.getId() + ":" + movie.getTitle() + ":" + xbox.getmediaId() );
                    // create a Map to store the media IDs
                    //mediaIDs = new HashMap<>();
                    // add the Xbox object to the Map
                   // if (!mediaIDs.containsKey(xbox.getmediaId())) {  mediaIDs.put( xbox.getmediaId(),movie.getId()); } else break;
                    Movie finalMovie = movie;
                    mediaIDs.computeIfAbsent(xbox.getmediaId(), key -> finalMovie.getId());
                    // Retrieve the key and value from the HashMap
                    String key = mediaIDs.keySet().iterator().next();
                    Integer value = mediaIDs.values().iterator().next();

                    // check if the idMappings list already contains an IdMapping object with the same value
                    if (!idMappings.stream().anyMatch(idMapping -> idMapping.getInternalId()==value)) {
                        IdMapping idMapping = new IdMapping(value, key);
                        idMappings.add(idMapping);
                    }


                    if (databaseType == DatabaseType.XBOX) {
                        LOGGER.info("Matching Xbox feed to internal database...");
                        List<Person> movieActors = this.movieActors.get(movie.getId());
                        if (movieActors != null) {
                            for (Person person : movieActors) {
                                if (person.getRole().equals("cast")) {
                                    actors = actors.replaceAll("\\b" + person.getName() + "\\b", "");
                                } else if (person.getRole().equals("director")) {
                                    director = director.replaceAll("\\b" + person.getName() + "\\b", "");
                                }
                            }
                        }
                        movie.setActors(actors);
                        movie.setDirector(director);
                    }
                }

            });

            LOGGER.info("Total items matched from code: " + idMappings.size());
            LOGGER.info("Map mediaIDs size: " + mediaIDs.size());
        return idMappings;
     }

    }

