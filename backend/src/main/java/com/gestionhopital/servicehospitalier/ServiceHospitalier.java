package com.gestionhopital.servicehospitalier;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.medecin.Medecin;
import java.util.List;
import com.gestionhopital.salle.Salle;
@Entity
@Table(name = "servicehospitalier")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceHospitalier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(nullable = false, unique = true)
    private String nom;

    private String description;

    @OneToMany(mappedBy = "serviceHospitalier")
    private List<Medecin> medecins;

    @OneToMany(mappedBy = "serviceHospitalier")
    private List<Salle> salles;

}
