package com.gestionhopital.medecinspecialiste;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.medecin.Medecin;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "medecinspecialiste")
@DiscriminatorValue("MEDECINSPECIALISTE")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class MedecinSpecialiste extends Medecin {

    @Column(nullable = false)
    private String sousSpecialite;

    @Column(nullable = false)
    private Double tarifConsultation;

}
