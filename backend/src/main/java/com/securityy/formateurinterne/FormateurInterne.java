package com.securityy.formateurinterne;

import jakarta.persistence.*;
import lombok.*;
import com.securityy.formateur.Formateur;
import lombok.experimental.SuperBuilder;
@Entity
@Table(name = "formateurinterne")
@DiscriminatorValue("FORMATEURINTERNE")
@PrimaryKeyJoinColumn
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class FormateurInterne extends Formateur {

    @Column(nullable = false)
    private Double salaireMensuel;

}
