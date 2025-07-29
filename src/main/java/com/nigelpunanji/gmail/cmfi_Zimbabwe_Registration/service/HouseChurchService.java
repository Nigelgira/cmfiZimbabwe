package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.HouseChurch;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.People;

import java.util.List;
import java.util.Map;

public interface HouseChurchService {
    List<HouseChurch> getAllHouseChurch();
    HouseChurch saveHouseChurch(HouseChurch houseChurch);
    HouseChurch updateHouseChurch(Long id);

    HouseChurch getHouseChurchById(Long id);

    void deleteHouseChurchById(Long id);

    boolean existsByName(HouseChurch houseChurch);
    HouseChurch getHouseChurchWithMostPeople();
    String getTopHouseChurch();

    // Get all churches with member counts
    Map<String, Long> getAllChurchMemberCounts();
}
