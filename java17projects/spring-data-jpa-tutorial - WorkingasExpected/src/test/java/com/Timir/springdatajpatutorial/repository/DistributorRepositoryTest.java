package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Distributor;
import com.Timir.springdatajpatutorial.entity.Movie;
import com.Timir.springdatajpatutorial.entity.Producer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class DistributorRepositoryTest {
    @Autowired
    private DistributorRepository distributorRepository;

    @Test
    public void saveDistributorWithProducerandMovie() {

        Movie movie = Movie.builder()
                .id(35)
                .title("ManytoManyByDistributor")
                .year(2024)
                .build();
        Producer prod = Producer.builder()
                .name("Disney")
                .budget(100)
                .url("disney.com") .movieBdir(movie) //producer is tied with movie. oneto1
                .build();
        Distributor diSt = Distributor
                .builder()
                .distName("REGAL")
                .distphone("01212")
                .build();
        diSt.addProducers(prod);
        distributorRepository.save(diSt);
    }
}