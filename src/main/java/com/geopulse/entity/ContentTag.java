package com.geopulse.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "content_tags")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContentTag {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "content_id", nullable = false)
    private Long contentId;

    @Column(name = "content_type", nullable = false)
    private String contentType;

    @Column(name = "tag_type", nullable = false)
    private String tagType;

    @Column(name = "tag_value", nullable = false)
    private String tagValue;
}
