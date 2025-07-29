package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.HouseChurch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface HouseChurchRepository extends JpaRepository<HouseChurch, Long> {
    void deleteHouseChurchById(Long id);

    boolean existsByName(String name);

    @Query("SELECT p.houseChurch, COUNT(p) FROM HouseChurch p GROUP BY p.houseChurch ORDER BY COUNT(p) DESC")
    List<Object[]> findMembersCountPerHouseChurch();

    HouseChurch findByHouseChurch(String houseChurch);


}
