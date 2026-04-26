package com.geopulse.repository;

import com.geopulse.entity.ContentTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ContentTagRepository extends JpaRepository<ContentTag, Long> {
    List<ContentTag> findByContentIdAndContentType(Long contentId, String contentType);
    List<ContentTag> findByTagTypeAndTagValue(String tagType, String tagValue);
    List<ContentTag> findByTagType(String tagType);
}
