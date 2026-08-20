package com.gestionhopital.patient;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.rendezvous.RendezVous;
import java.util.List;
import java.util.Date;
import com.gestionhopital.user.User;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "patient")
@DiscriminatorValue("PATIENT")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class Patient extends User {

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private Date dateNaissance;

    @OneToMany(mappedBy = "patient")
    private List<RendezVous> rendezVous;

}
