package com.geopulse.repository;

import com.geopulse.entity.CountryProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CountryProfileRepository extends JpaRepository<CountryProfile, Long> {
    Optional<CountryProfile> findByCountryId(Long countryId);
    Optional<CountryProfile> findByCountryIsoCode(String isoCode);
}
