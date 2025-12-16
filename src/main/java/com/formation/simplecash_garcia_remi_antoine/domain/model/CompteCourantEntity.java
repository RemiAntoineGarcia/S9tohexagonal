package com.formation.simplecash_garcia_remi_antoine.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompteCourantEntity {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Client client;

    private long Solde;
    private long Decouvert;
}
