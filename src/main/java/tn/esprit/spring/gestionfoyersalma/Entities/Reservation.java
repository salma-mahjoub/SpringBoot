package tn.esprit.spring.gestionfoyersalma.Entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Reservation implements Serializable {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    String idReservation;
    LocalDate anneeUniversitaire;
    boolean estValide;
    @ToString.Exclude

    @ManyToMany(mappedBy = "reservations")
    List<Etudiant> etudiants;
    @ToString.Exclude

    @ManyToMany(mappedBy = "reservations")
    List<Chambre> chambres;
}
