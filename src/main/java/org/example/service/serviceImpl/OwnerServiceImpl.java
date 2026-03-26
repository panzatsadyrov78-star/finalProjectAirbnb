package org.example.service.serviceImpl;

import org.example.entity.Owner;
import org.example.repository.OwnerRepository;
import org.example.repository.repositoryImpl.OwnerRepositoryImpl;
import org.example.service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements OwnerService {
    private final OwnerRepository ownerRepository=new OwnerRepositoryImpl();
    @Override
    public void createOwner(Owner owner) {
        ownerRepository.createOwner(owner);

    }

    @Override
    public Owner getOwnerById(Long id) {
       return ownerRepository.getOwnerById(id);

    }

    @Override
    public List<Owner> getAllOwner() {
       return ownerRepository.getAllOwner();


    }

    @Override
    public void updateOwner(Long id, Owner owner) {
        ownerRepository.updateOwner(id,owner);

    }

    @Override
    public void deleteOwner(Long id) {
        ownerRepository.deleteOwner(id);

    }
}
