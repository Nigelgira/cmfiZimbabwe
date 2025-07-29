package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.People;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeopleRepository extends JpaRepository<People, Long> {
    void deletePeopleById(Long id);

    boolean existsByName(String name);
}
