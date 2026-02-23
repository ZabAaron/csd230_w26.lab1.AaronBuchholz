package csd230.lab1.Controllers;

import csd230.lab1.entities.DiscMagEntity;
import csd230.lab1.repositories.DiscMagRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "DiscMag REST API", description = "JSON API for managing disc magazines")
@RestController
@RequestMapping("/api/rest/discmags")
@CrossOrigin(origins = "*")
public class DiscMagRestController {

    private final DiscMagRepository discMagRepository;

    public DiscMagRestController(DiscMagRepository discMagRepository) {
        this.discMagRepository = discMagRepository;
    }

    @Operation(summary = "Get all disc magazines", description = "Returns a list of all disc magazines in JSON format")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved list")
    @GetMapping
    public List<DiscMagEntity> all() {
        return discMagRepository.findAll();
    }

    @Operation(summary = "Get a disc magazine by ID", description = "Returns a single disc magazine based on its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Disc magazine found"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @GetMapping("/{id}")
    public DiscMagEntity getDiscMag(@PathVariable Long id) {
        return discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
    }

    @Operation(summary = "Create a new disc magazine", description = "Creates a new disc magazine and returns the created object")
    @ApiResponse(responseCode = "200", description = "Disc magazine created successfully")
    @PostMapping
    public DiscMagEntity newDiscMag(@RequestBody DiscMagEntity newDiscMag) {
        return discMagRepository.save(newDiscMag);
    }

    @Operation(summary = "Update a disc magazine", description = "Replaces an existing disc magazine with new info")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Disc magazine updated"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @PutMapping("/{id}")
    public DiscMagEntity replaceDiscMag(@RequestBody DiscMagEntity newDiscMag, @PathVariable Long id) {
        return discMagRepository.findById(id)
                .map(discMag -> {
                    discMag.setTitle(newDiscMag.getTitle());
                    discMag.setPrice(newDiscMag.getPrice());
                    discMag.setCopies(newDiscMag.getCopies());
                    discMag.setOrderQty(newDiscMag.getOrderQty());
                    discMag.setCurrentIssue(newDiscMag.getCurrentIssue());
                    discMag.setHasDisc(newDiscMag.isHasDisc());
                    return discMagRepository.save(discMag);
                })
                .orElseGet(() -> {
                    newDiscMag.setId(id);
                    return discMagRepository.save(newDiscMag);
                });
    }

    @Operation(summary = "Delete a disc magazine", description = "Deletes a disc magazine by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Disc magazine deleted"),
            @ApiResponse(responseCode = "404", description = "Disc magazine not found")
    })
    @DeleteMapping("/{id}")
    public void deleteDiscMag(@PathVariable Long id) {
        DiscMagEntity discMag = discMagRepository.findById(id)
                .orElseThrow(() -> new DiscMagNotFoundException(id));
        discMagRepository.deleteById(id);
    }
}