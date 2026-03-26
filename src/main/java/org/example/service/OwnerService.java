package org.example.service;

import org.example.entity.Owner;

import java.util.List;

public interface OwnerService {
    void createOwner(Owner owner);
    Owner getOwnerById(Long Id);
    List<Owner> getAllOwner();
    void updateOwner(Long id, Owner owner);
    void deleteOwner(Long id);
}
