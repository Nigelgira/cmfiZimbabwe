package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.People;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.repository.PeopleRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@Data
public class PeopleServiceImpl implements PeopleService{
    @Autowired
    private PeopleRepository peopleRepo;
    @Override
    public List<People> getAllPeople() {
        return peopleRepo.findAll();
    }

    @Override
    public People savePeople(People people) {
        return peopleRepo.save(people);
    }

    @Override
    public People getPeopleById(Long id) {
        return peopleRepo.getById(id);
    }

    @Override
    public People updatePeople(Long id) {
        People user = new People();
        user.setName(user.getName());
        user.setAge(user.getAge());
        user.setGender(user.getGender());
        user.setAddress(user.getAddress());
        user.setPhoneNumber(user.getPhoneNumber());
        user.setEmail(user.getEmail());
        user.setLocality(user.getLocality());
        user.setSchool(user.getSchool());
        user.setStatus(user.getStatus());
        user.setLevel(user.getLevel());

        return peopleRepo.save(user);
    }

    @Override
    @Transactional
    public void deletePeopleById(Long id) {
        peopleRepo.deleteById(id);
    }

    @Override
    public boolean existsByName(People people) {
        return peopleRepo.existsByName(people.getName());
    }


}
