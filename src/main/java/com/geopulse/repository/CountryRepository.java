package com.geopulse.repository;

import com.geopulse.entity.Country;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country, Long> {
    Optional<Country> findByIsoCode(String isoCode);
    Optional<Country> findByName(String name);
    List<Country> findByRegion(String region);
    List<Country> findByIsoCodeIn(List<String> isoCodes);
    boolean existsByIsoCode(String isoCode);
}
