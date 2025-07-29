package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.HouseChurch;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.HouseChurchRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Data
public class HouseChurchServiceImpl implements HouseChurchService{
    @Autowired
    private HouseChurchRepository houseChurchRepo;

    @Override
    public List<HouseChurch> getAllHouseChurch() {
        return houseChurchRepo.findAll();
    }

    @Override
    public HouseChurch saveHouseChurch(HouseChurch houseChurch) {
        return houseChurchRepo.save(houseChurch);
    }

    @Override
    public HouseChurch getHouseChurchById(Long id) {
        return houseChurchRepo.getById(id);
    }

    @Override
    public HouseChurch updateHouseChurch(Long id) {
        HouseChurch user = new HouseChurch();
        user.setName(user.getName());
        user.setAge(user.getAge());
        user.setGender(user.getGender());
        user.setAddress(user.getAddress());
        user.setPhoneNumber(user.getPhoneNumber());
        user.setEmail(user.getEmail());
        user.setLocality(user.getLocality());
        user.setHouseChurch(user.getHouseChurch());
        user.setStatus(user.getStatus());
        user.setLevel(user.getLevel());

        return houseChurchRepo.save(user);
    }

    @Override
    @Transactional
    public void deleteHouseChurchById(Long id) {
        houseChurchRepo.deleteById(id);
    }


    @Override
    public boolean existsByName(HouseChurch houseChurch) {
        return houseChurchRepo.existsByName(houseChurch.getName());
    }

    @Override
    public HouseChurch getHouseChurchWithMostPeople() {
        return null;
    }


    @Override
    public String getTopHouseChurch() {
        List<Object[]> results = houseChurchRepo.findMembersCountPerHouseChurch();
        if (results.isEmpty()) {
            return null; // no data
        }
        return (String) results.get(0)[0]; // name of the church with most members
    }

    @Override
    public Map<String, Long> getAllChurchMemberCounts() {
        List<Object[]> results = houseChurchRepo.findMembersCountPerHouseChurch();
        Map<String, Long> chartData = new LinkedHashMap<>();
        for (Object[] row : results) {
            String churchName = (String) row[0];
            Long count = (Long) row[1];
            chartData.put(churchName, count);
        }
        return chartData;
    }

}
