package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.HouseChurch;
import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.service.HouseChurchService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;

@Controller
@Data
public class HouseChurchController {
    @Autowired
    private HouseChurchService houseChurchService;
    @GetMapping("/house")
    public String listHouseChurch(Model model) {
        List<HouseChurch> houseChurchouseList = houseChurchService.getAllHouseChurch();
        model.addAttribute("peopleList", houseChurchouseList);
        return "houselist";
    }


    @GetMapping("/house/new")
    public String showCreateForm(Model model) {
        model.addAttribute("people", new HouseChurch());
        return "createhouse";
    }


    @PostMapping("/house/new")
    public String saveHouseChurch(@ModelAttribute("people") HouseChurch houseChurch, RedirectAttributes redirectAttributes) {
        boolean exists = houseChurchService.existsByName(houseChurch);

        if (exists) {

            redirectAttributes.addFlashAttribute("message", "Person already exists!");
            return "redirect:/house/new";
        } else {
            houseChurchService.saveHouseChurch(houseChurch);
            redirectAttributes.addFlashAttribute("message", "Person added successfully!");
            return "redirect:/house/new";
        }
    }

    @GetMapping("/house/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        HouseChurch houseChurch = houseChurchService.getHouseChurchById(id);
        model.addAttribute("house", houseChurch);
        return "updatehouse";
    }


    @PostMapping("/house/update/{id}")
    public String updateHouseChurch(@PathVariable Long id, @ModelAttribute("house") HouseChurch houseChurch, RedirectAttributes attributes) {
        houseChurch.setId(id);
        attributes.addFlashAttribute("message", "Person updated successfully!");
        houseChurch.saveHouseChurch(houseChurch);
        return "redirect:/house";
    }


    @GetMapping("/house/delete/{id}")
    public String deleteHouseChurch(@PathVariable Long id) {
        houseChurchService.deleteHouseChurchById(id);
        return "redirect:/house";
    }

//    @GetMapping("/stats")
//    public String showHouseChurchStats(Model model) {
//        HouseChurch topHouseChurch = houseChurchService.getHouseChurchWithMostPeople();
//
//        // Add the full HouseChurch entity to the model
//        model.addAttribute("topHouseChurch", topHouseChurch);
//
//        // Optional: Add other data, e.g., for bar graphs
//        // model.addAttribute("otherData", ...);
//
//        return "statistics";
//    }
@GetMapping("/stats")
public String showChurchTrends(Model model) {
    String topChurch = houseChurchService.getTopHouseChurch();
    Map<String, Long> allChurches = houseChurchService.getAllChurchMemberCounts();

    model.addAttribute("topChurch", topChurch);
    model.addAttribute("churchData", allChurches);
    return "statistics"; // Thymeleaf template
}


}
