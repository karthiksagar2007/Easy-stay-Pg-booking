package com.easystay.repository;

import com.easystay.model.PgListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PgListingRepository extends JpaRepository<PgListing, String> {
    List<PgListing> findByArea(String area);
}
