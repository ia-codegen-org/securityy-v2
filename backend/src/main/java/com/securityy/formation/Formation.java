package com.securityy.formation;

import jakarta.persistence.*;
import lombok.*;
import com.securityy.categorie.Categorie;
import com.securityy.session.Session;
import java.util.List;
import com.securityy.formateur.Formateur;
@Entity
@Table(name = "formation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Formation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "created_by")
    private String createdBy;

    @Column(nullable = false)
    private String titre;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private Integer dureeHeures;

    @Column(nullable = false)
    private String niveau;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    @OneToMany(mappedBy = "formation")
    private List<Session> sessions;

    @ManyToMany(mappedBy = "formations")
    private List<Formateur> formateurs;

}
