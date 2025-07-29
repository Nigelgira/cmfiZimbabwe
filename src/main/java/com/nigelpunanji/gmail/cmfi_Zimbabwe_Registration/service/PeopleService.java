package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.People;

import java.util.List;

public interface PeopleService {
    List<People> getAllPeople();
    People savePeople(People people);
    People updatePeople(Long id);

    People getPeopleById(Long id);

    void deletePeopleById(Long id);

    boolean existsByName(People people);
}
