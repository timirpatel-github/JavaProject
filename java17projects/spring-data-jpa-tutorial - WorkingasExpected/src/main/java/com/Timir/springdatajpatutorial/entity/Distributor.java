package com.Timir.springdatajpatutorial.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Distributor { //many producer work with many Distributor
    @Id
    @SequenceGenerator(  name = "distributor_sequence", sequenceName = "distributor_sequence", allocationSize = 1 )
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "distributor_sequence"    )
    private int distId;
    private String distName;
    private String distphone;

    @ManyToMany(  cascade = CascadeType.ALL   )
    @JoinTable(  name = "producer_Distributor_map",
       joinColumns = @JoinColumn(   name = "dist_id",referencedColumnName = "distId"  ),//name = dbcolumn
       inverseJoinColumns = @JoinColumn(  name = "producer_id", referencedColumnName = "producerId"  ) //refcol = classnamefield
    )
    //private Producer producer;
    private List<Producer> producers ;//= new ArrayList<>();

    public void addProducers(Producer producer){
        if(producer != null)  producers = new ArrayList<>();
          producers.add(producer);
    }
}
