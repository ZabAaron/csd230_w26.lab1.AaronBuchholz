package csd230.lab1.Controllers;

import csd230.lab1.entities.MagazineEntity;
import csd230.lab1.repositories.MagazineRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Magazine REST API", description = "JSON API for managing magazines")
@RestController
@RequestMapping("/api/rest/magazines")
@CrossOrigin(origins = "*")
public class MagazineRestController {

    private final MagazineRepository magazineRepository;

    public MagazineRestController(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    @Operation(summary = "Get all magazines", description = "Returns a list of all magazines in JSON format")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
    @GetMapping
    public List<MagazineEntity> all() {
        return magazineRepository.findAll();
    }

    @Operation(summary = "Get a magazine by ID", description = "Returns a single magazine based on its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Magazine found"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })
    @GetMapping("/{id}")
    public MagazineEntity getMagazine(@PathVariable Long id) {
        return magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
    }

    @Operation(summary = "Create a new magazine", description = "Creates a new magazine and returns the created object")
    @ApiResponse(responseCode = "200", description = "Magazine created successfully")
    @PostMapping
    public MagazineEntity newMagazine(@RequestBody MagazineEntity newMagazine) {
        System.out.println("=== Received POST request to create magazine ===");
        System.out.println("Title: " + newMagazine.getTitle());
        System.out.println("Price: " + newMagazine.getPrice());
        System.out.println("Copies: " + newMagazine.getCopies());
        System.out.println("OrderQty: " + newMagazine.getOrderQty());
        System.out.println("CurrentIssue: " + newMagazine.getCurrentIssue());
        System.out.println("CurrentIssue class: " +
                (newMagazine.getCurrentIssue() != null ?
                        newMagazine.getCurrentIssue().getClass().getName() : "null"));
        System.out.println("===============================================");

        return magazineRepository.save(newMagazine);
    }

    @Operation(summary = "Update a magazine", description = "Replaces an existing magazine with new data")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Magazine updated"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })
    @PutMapping("/{id}")
    public MagazineEntity replaceMagazine(@RequestBody MagazineEntity newMagazine, @PathVariable Long id) {
        return magazineRepository.findById(id)
                .map(magazine -> {
                    magazine.setTitle(newMagazine.getTitle());
                    magazine.setPrice(newMagazine.getPrice());
                    magazine.setCopies(newMagazine.getCopies());
                    magazine.setOrderQty(newMagazine.getOrderQty());
                    magazine.setCurrentIssue(newMagazine.getCurrentIssue());
                    return magazineRepository.save(magazine);
                })
                .orElseGet(() -> {
                    newMagazine.setId(id);
                    return magazineRepository.save(newMagazine);
                });
    }

    @Operation(summary = "Delete a magazine", description = "Deletes a magazine by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Magazine deleted"),
            @ApiResponse(responseCode = "404", description = "Magazine not found")
    })

    @DeleteMapping("/{id}")
    public void deleteMagazine(@PathVariable Long id) {
        MagazineEntity magazine = magazineRepository.findById(id)
                .orElseThrow(() -> new MagazineNotFoundException(id));
        magazineRepository.deleteById(id);
    }
}