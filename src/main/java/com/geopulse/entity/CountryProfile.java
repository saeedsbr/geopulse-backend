package com.geopulse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "country_profiles")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CountryProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id", nullable = false, unique = true)
    private Country country;

    @Column(name = "political_system")
    private String politicalSystem;

    @Column(name = "current_leadership")
    private String currentLeadership;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String summary;

    @Lob
    @Column(name = "war_history", columnDefinition = "TEXT")
    private String warHistory;

    @Lob
    @Column(name = "conflict_record", columnDefinition = "TEXT")
    private String conflictRecord;

    @Lob
    @Column(name = "strategic_programs", columnDefinition = "TEXT")
    private String strategicPrograms;

    @Lob
    @Column(name = "intelligence_assessment", columnDefinition = "TEXT")
    private String intelligenceAssessment;

    @Column
    private Long population;

    @Column(name = "gdp_usd")
    private Long gdpUsd;

    @Column(name = "military_strength")
    private String militaryStrength;

    @Column(name = "last_updated")
    private LocalDateTime lastUpdated;
}
