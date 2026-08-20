package com.gestionhopital.salle;

import jakarta.persistence.*;
import lombok.*;
import com.gestionhopital.servicehospitalier.ServiceHospitalier;
import com.gestionhopital.medecin.Medecin;
import java.util.List;
@Entity
@Table(name = "salle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(nullable = false, unique = true)
    private String nom;

    @Column(nullable = false)
    private Integer capaciteMax;

    @ManyToOne
    @JoinColumn(name = "serviceHospitalier_id")
    private ServiceHospitalier serviceHospitalier;

    @ManyToMany(mappedBy = "salles")
    private List<Medecin> medecins;

}
