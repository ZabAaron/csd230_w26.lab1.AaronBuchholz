package csd230.lab1.Controllers;

import csd230.lab1.entities.MagazineEntity;
import csd230.lab1.repositories.MagazineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Magazines", description = "Web interface for magazine management")
@Controller
@RequestMapping("/magazines")
public class MagazineController {

    @Autowired
    private MagazineRepository magazineRepository;

    @Operation(summary = "Get all magazines", description = "Returns the HTML view of the magazine list")
    @GetMapping
    public String getAllMagazines(Model model) {
        model.addAttribute("magazines", magazineRepository.findAll());
        return "magazineList";
    }

    @GetMapping("/{id}")
    public String getMagazineById(@PathVariable Long id, Model model) {
        MagazineEntity magazine = magazineRepository.findById(id).orElse(null);
        model.addAttribute("magazine", magazine);
        return "magazineDetails";
    }

    @GetMapping("/add")
    public String addMagazineForm(Model model) {
        model.addAttribute("magazine", new MagazineEntity());
        return "addMagazine";
    }

    @PostMapping("/add")
    public String addMagazine(@ModelAttribute MagazineEntity magazine) {
        magazineRepository.save(magazine);
        return "redirect:/magazines";
    }

    @GetMapping("/edit/{id}")
    public String editMagazineForm(@PathVariable Long id, Model model) {
        MagazineEntity magazine = magazineRepository.findById(id).orElse(null);
        model.addAttribute("magazine", magazine);
        return "editMagazine";
    }

    @PostMapping("/edit/{id}")
    public String editMagazine(@PathVariable Long id, @ModelAttribute MagazineEntity updatedMagazine) {
        MagazineEntity existingMagazine = magazineRepository.findById(id).orElse(null);
        if (existingMagazine != null) {
            existingMagazine.setTitle(updatedMagazine.getTitle());
            existingMagazine.setPrice(updatedMagazine.getPrice());
            existingMagazine.setCopies(updatedMagazine.getCopies());
            existingMagazine.setOrderQty(updatedMagazine.getOrderQty());
            existingMagazine.setCurrentIssue(updatedMagazine.getCurrentIssue());
            magazineRepository.save(existingMagazine);
        }
        return "redirect:/magazines";
    }

    @GetMapping("/delete/{id}")
    public String deleteMagazine(@PathVariable Long id) {
        magazineRepository.deleteById(id);
        return "redirect:/magazines";
    }
}