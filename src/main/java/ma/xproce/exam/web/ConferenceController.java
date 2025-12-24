package ma.xproce.exam.web;

import ma.xproce.exam.dao.entities.Conference;
import jakarta.validation.Valid;
import ma.xproce.exam.metier.service.ConferenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.Mapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.util.List;

@Controller
public class ConferenceController {

    @Autowired
    ConferenceService conferenceManager;

    @GetMapping("/conferences")
    public String getConferencesPage(Model model) {
        List<Conference> conferences = conferenceManager.findAll();
        model.addAttribute("conferences", conferences);
        return "index";
    }

    @GetMapping("/addConference")
    public String getAddConferencePage(Model model) {
        model.addAttribute("conference", new Conference());
        return "addConference";
    }


    @PostMapping("/addConference")
    public String addConference(Model model , @Valid Conference conference , BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "addConference";
        }
        conferenceManager.save(conference);
        return "redirect:/conferences";
    }


    @GetMapping("/deleteConference")
    public String deleteConference(Model model , @RequestParam(name = "id") Long id) {

        if (conferenceManager.deleteById(id)){
            return "redirect:/conferences";
        }
        else{
            return "erreur";
        }
    }
}
