package org.example.repository;

import org.example.entity.Owner;

import java.util.List;

public interface OwnerRepository {
    void createOwner(Owner owner);
    Owner getOwnerById(Long Id);
    List<Owner> getAllOwner();
    void updateOwner(Long id, Owner owner);
    void deleteOwner(Long id);
}
