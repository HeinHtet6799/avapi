package com.escl.avapi.services;

import com.escl.avapi.entities.Supplier;
import com.escl.avapi.repositories.SupplierRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> findAll(){
        return supplierRepository.findAll();
    }

    public Supplier findById(Long id){
        return supplierRepository.findById(id).get();
    }

    public Supplier save(Supplier supplier){
        return supplierRepository.save(supplier);
    }

    public Supplier update(Long id, Supplier supplier){
        Supplier existing = supplierRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Supplier with id " + id + " not found!"
                ));
        existing.setName(supplier.getName());
        existing.setAddress(supplier.getAddress());
        existing.setTel(supplier.getTel());
        existing.setEmail(supplier.getEmail());

        return supplierRepository.save(existing);
    }

    public void deleteSupplier(Long id){
        Supplier existing = supplierRepository.findById(id)
                        .orElseThrow(()-> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Supplier with id " + id + " not found!"
                        ));
        try {
            supplierRepository.delete(existing);
        }catch (DataIntegrityViolationException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Supplier with id " + id + " already deleted!");
        }
    }
}
