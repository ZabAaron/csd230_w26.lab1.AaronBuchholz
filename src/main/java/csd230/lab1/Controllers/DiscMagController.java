package csd230.lab1.Controllers;

import csd230.lab1.entities.DiscMagEntity;
import csd230.lab1.repositories.DiscMagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "DiscMags", description = "Web interface for disc magazine management")
@Controller
@RequestMapping("/discmags")
public class DiscMagController {

    @Autowired
    private DiscMagRepository discMagRepository;

    @Operation(summary = "Get all disc magazines", description = "Returns the HTML view of the disc magazine list")
    @GetMapping
    public String getAllDiscMags(Model model) {
        model.addAttribute("discmags", discMagRepository.findAll());
        return "discMagList";
    }

    @GetMapping("/{id}")
    public String getDiscMagById(@PathVariable Long id, Model model) {
        DiscMagEntity discMag = discMagRepository.findById(id).orElse(null);
        model.addAttribute("discmag", discMag);
        return "discMagDetails";
    }

    @GetMapping("/add")
    public String addDiscMagForm(Model model) {
        model.addAttribute("discmag", new DiscMagEntity());
        return "addDiscMag";
    }

    @PostMapping("/add")
    public String addDiscMag(@ModelAttribute DiscMagEntity discMag) {
        discMagRepository.save(discMag);
        return "redirect:/discmags";
    }

    @GetMapping("/edit/{id}")
    public String editDiscMagForm(@PathVariable Long id, Model model) {
        DiscMagEntity discMag = discMagRepository.findById(id).orElse(null);
        model.addAttribute("discmag", discMag);
        return "editDiscMag";
    }

    @PostMapping("/edit/{id}")
    public String editDiscMag(@PathVariable Long id, @ModelAttribute DiscMagEntity updatedDiscMag) {
        DiscMagEntity existingDiscMag = discMagRepository.findById(id).orElse(null);
        if (existingDiscMag != null) {
            existingDiscMag.setTitle(updatedDiscMag.getTitle());
            existingDiscMag.setPrice(updatedDiscMag.getPrice());
            existingDiscMag.setCopies(updatedDiscMag.getCopies());
            existingDiscMag.setOrderQty(updatedDiscMag.getOrderQty());
            existingDiscMag.setCurrentIssue(updatedDiscMag.getCurrentIssue());
            existingDiscMag.setHasDisc(updatedDiscMag.isHasDisc());
            discMagRepository.save(existingDiscMag);
        }
        return "redirect:/discmags";
    }

    @GetMapping("/delete/{id}")
    public String deleteDiscMag(@PathVariable Long id) {
        discMagRepository.deleteById(id);
        return "redirect:/discmags";
    }
}