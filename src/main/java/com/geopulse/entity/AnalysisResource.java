package com.geopulse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "analysis_resources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisResource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String slug;

    @Column(nullable = false)
    private String title;

    @Lob
    @Column(nullable = false, columnDefinition = "TEXT")
    private String summary;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String source;

    @Column(name = "resource_url", nullable = false, length = 1000)
    private String resourceUrl;

    @Column(name = "source_country_iso", nullable = false, length = 3)
    private String sourceCountryIso;

    @Column(name = "source_country_name", nullable = false)
    private String sourceCountryName;

    @Column(nullable = false)
    private String region;

    @Column(name = "topic_tags", nullable = false, length = 1000)
    private String topicTags;

    private String analyst;

    private String platform;

    @Column(name = "published_at", nullable = false)
    private LocalDateTime publishedAt;

    @Column(name = "fetched_at", nullable = false)
    private LocalDateTime fetchedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id")
    private Country country;
}
