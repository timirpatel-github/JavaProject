package com.Timir.springdatajpatutorial.repository;

import com.Timir.springdatajpatutorial.entity.Movie;
import com.Timir.springdatajpatutorial.entity.Producer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class ProducerRepositoryTest {
    @Autowired
    private ProducerRepository producerRepository;
    @Test
    public void saveProducer() {
    Movie m = Movie.builder().id(31).title("OneToOneBYproducer").year(2023) .build();
    Producer p = Producer.builder().producerId(1).name("WarnerBros").url("adsf.com").budget(20d)
            .movieBdir(m) //for this object we have defined optional = false
            .build();
    producerRepository.save(p);
    }
    @Test
    public void printAllProducers() {
        List<Producer> p = producerRepository.findAll();
        System.out.println("producers = " + p);
    }

}