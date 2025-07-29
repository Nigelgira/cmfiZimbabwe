package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.People;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service.PeopleService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
@Controller
@Data
@RequestMapping("/people")
public class PeopleController {
    @Autowired
    private PeopleService peopleService;
    @GetMapping("/home")
    public String home(){
        return"home";
    }
    @GetMapping("/images")
    public String image(){
        return"pictures";
    }


    @GetMapping
    public String listPeople(Model model) {
        List<People> peopleList = peopleService.getAllPeople();
        model.addAttribute("peopleList", peopleList);
        return "list";
    }


    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("people", new People());
        return "create";
    }


    @PostMapping("/new")
    public String savePeople(@ModelAttribute("people") People people, RedirectAttributes redirectAttributes) {
        boolean exists = peopleService.existsByName(people);

        if (exists) {

            redirectAttributes.addFlashAttribute("message", "Person already exists!");
            return "redirect:/people/new";
        } else {

            peopleService.savePeople(people);
            redirectAttributes.addFlashAttribute("message", "Person added successfully!");
            return "redirect:/people/new";
        }
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        People people = peopleService.getPeopleById(id);
        model.addAttribute("people", people);
        return "update";
    }


    @PostMapping("/update/{id}")
    public String updatePeople(@PathVariable Long id, @ModelAttribute("people") People people, RedirectAttributes attributes) {
        people.setId(id);
        attributes.addFlashAttribute("message", "Person updated successfully!");
        peopleService.savePeople(people);
        return "redirect:/people";
    }


    @GetMapping("/delete/{id}")
    public String deletePeople(@PathVariable Long id) {
        peopleService.deletePeopleById(id);
        return "redirect:/people";
    }
}
