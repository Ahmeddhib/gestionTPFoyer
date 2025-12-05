package com.esprit.gestionfoyertp.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Data
public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idBloc;
	private String nomBloc;
    private Long capaciteBloc;


    @ManyToOne
    @JoinColumn(name = "foyer_id")
    @JsonIgnore
    private Foyer foyer;


    // Relation : 1 Bloc → * Chambre
    @OneToMany(mappedBy = "bloc", fetch = FetchType.EAGER)
    @JsonIgnoreProperties({"bloc", "reservations"})
    private List<Chambre> chambres;

}
