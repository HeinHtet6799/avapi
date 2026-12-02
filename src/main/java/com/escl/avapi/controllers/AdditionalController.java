package com.escl.avapi.controllers;

import com.escl.avapi.entities.Additional;
import com.escl.avapi.services.AdditionalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/additional")
@CrossOrigin(origins = "*")
public class AdditionalController {


    private AdditionalService additionalService;

    public  AdditionalController(AdditionalService additionalService) {
        this.additionalService = additionalService;
    }

    @GetMapping
    public ResponseEntity<List<Additional>> getAllAdditionals() {
        return ResponseEntity.ok(additionalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Additional> getAdditionalById(@PathVariable Long id) {
        return ResponseEntity.ok(additionalService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Additional> createAdditional(@RequestBody Additional additional) {
        return ResponseEntity.ok(additionalService.save(additional));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Additional> updateAdditional(@PathVariable Long id, @RequestBody Additional additional) {
        return ResponseEntity.ok(additionalService.update(id,additional));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Additional> deleteAdditional(@PathVariable Long id) {
        additionalService.deleteAdditional(id);
        return ResponseEntity.ok().build();
    }
}
