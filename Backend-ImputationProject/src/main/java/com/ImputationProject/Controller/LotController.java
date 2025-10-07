package com.ImputationProject.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ImputationProject.Service.LotService;
import com.ImputationProject.model.*;


@RestController
@RequestMapping("/Lot")
@CrossOrigin(origins = "http://localhost:5173")

public class LotController {
	
	@Autowired
    private LotService lotService;

    @GetMapping
    public List<Lot> getAllLots() {
        return lotService.getAllLots();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lot> getLotById(@PathVariable Long id) {
        return ResponseEntity.ok(lotService.getLotById(id));
    }

   
    @PostMapping
    public Lot createLot(@RequestBody Lot lot) {
        return lotService.createLot(lot);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lot> updateLot(@PathVariable Long id, @RequestBody Lot lotDetails) {
        return ResponseEntity.ok(lotService.updateLot(id, lotDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLot(@PathVariable Long id) {
        lotService.deleteLot(id);
        return ResponseEntity.noContent().build();
    }


}
