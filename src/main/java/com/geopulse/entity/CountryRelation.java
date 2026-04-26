package com.geopulse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "country_relations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CountryRelation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false)
    private Country country;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "related_country_id", nullable = false)
    private Country relatedCountry;

    @Column(name = "relation_type", nullable = false)
    private String relationType;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column
    private Integer strength;
}
