package com.escl.avapi.services;

import com.escl.avapi.entities.Additional;
import com.escl.avapi.repositories.AdditionalRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class AdditionalService {

    private AdditionalRepository additionalRepository;

    public AdditionalService(AdditionalRepository additionalRepository) {
        this.additionalRepository = additionalRepository;
    }

    public List<Additional> findAll() {
        return additionalRepository.findAll();
    }

    public Additional findById(Long id) {
        return additionalRepository.findById(id).get();
    }

    public Additional save(Additional additional) {
        return additionalRepository.save(additional);
    }

    public Additional update(Long id, Additional additional) {
        Additional existing = additionalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Additional not found"
                ));
        existing.setValue(additional.getValue());
        return additionalRepository.save(existing);
    }

    public void deleteAdditional(Long id) {
        Additional existing = additionalRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Additional not found"
                ));
        try {
            additionalRepository.delete(existing);
        }catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Additional already deleted");
        }
    }
}
