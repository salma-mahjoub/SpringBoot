package tn.esprit.spring.gestionfoyersalma.Entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idBloc;
    String nomBloc;
    long capaciteBloc;
    @JsonIgnore
    @ManyToOne
@ToString.Exclude
    @JoinColumn(name = "idFoyer")
    Foyer foyer;
    @ToString.Exclude

    @JsonIgnore
    @OneToMany(mappedBy = "bloc")
    List<Chambre> chambres;



}
