package com.ImputationProject.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.ImputationProject.Repository.LotRepository;
import com.ImputationProject.model.*;



@Service
public class LotService {
	
	 @Autowired
	    private LotRepository lotRepository;

	    public List<Lot> getAllLots() {
	        return lotRepository.findAll();
	    }

	    public Lot getLotById(Long id) {
	        return lotRepository.findById(id).get();
	    }

	    public Lot createLot(Lot lot) {
	        return lotRepository.save(lot);
	    }

	    public Lot updateLot(Long id, Lot lotDetails) {
	        Lot lot = getLotById(id);
	        lot.setNom(lotDetails.getNom());
	        lot.setHeuresAllouees(lotDetails.getHeuresAllouees());
	        lot.setEtat(lotDetails.getEtat());
	        lot.setProjet(lotDetails.getProjet());
	        lot.setEquipe(lotDetails.getEquipe());
	        return lotRepository.save(lot);
	    }

	    public void deleteLot(Long id) {
	        Lot lot = getLotById(id);
	        lotRepository.delete(lot);
	    }
}
