package com.gestionhopital.medecingeneraliste;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.medecin.Medecin;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "medecingeneraliste")
@DiscriminatorValue("MEDECINGENERALISTE")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class MedecinGeneraliste extends Medecin {

    @Column(nullable = false)
    private String secteur;

    @Column(nullable = false)
    private Integer nbPatientsMax;

}
