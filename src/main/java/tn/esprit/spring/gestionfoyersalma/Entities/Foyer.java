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
public class Foyer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idFoyer;
    String nomFoyer;
    long capaciteFoyer;
    @JsonIgnore
    @ToString.Exclude

    @OneToOne(mappedBy = "foyer" )
    Universite universite;
    @ToString.Exclude

    @OneToMany(mappedBy = "foyer" , cascade = CascadeType.ALL)
    List<Bloc> blocs;
}
